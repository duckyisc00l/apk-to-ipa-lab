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
- droid-crash: start org.thoughtcrime.securesms.MainActivity: androidx.startup.StartupException: lateinit property _application has not been initialized
- droid-crash: uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-2: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-7: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-11: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-10: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-8: java.lang.ExceptionInInitializerError
- droid-crash: uncaught on signal-bounded-12: androidx.startup.StartupException: lateinit property _application has not been initialized
- droid-crash: uncaught on signal-bounded-13: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-9: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-16: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-17: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-14: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-20: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-15: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-18: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-19: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
- droid-crash: uncaught on signal-bounded-24: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-23: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-25: androidx.startup.StartupException: lateinit property provider has not been initialized
- droid-crash: uncaught on signal-bounded-22: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thoughtcrime.securesms density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.signal.storage.database.SqlCipherLibraryLoader.load(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$0(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$vv6743ogNBAaQNcivpzBaI7HMLg(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda1.run(Unknown Source)
	at org.thoughtcrime.securesms.util.AppStartup.execute(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.deletedCallEventManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$0Nym4vCp6A8C7hx7BdfmOX1rSSk(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getDeletedCallEventManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$15(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$H0B_3SL6GPDMlkpL0u_nAEBY0xk(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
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
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda1.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.settings(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.settings(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.initializeTrimThreadsByDateManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$FZJzt353WLt28YlTmH3IXg3UtC8(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda1.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.emoji(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.emoji(Unknown Source)
	at org.thoughtcrime.securesms.jobs.DownloadLatestEmojiDataJob.scheduleIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$17(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$4YMOa9ItQzDrhwP7k6YAIAYIPeA(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda1.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.emoji(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.emoji(Unknown Source)
	at org.thoughtcrime.securesms.jobs.EmojiSearchIndexDownloadJob.scheduleIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.svr(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshSvrCredentialsJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshSvrCredentialsJob.enqueueIfNecessary(Unknown Source)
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
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.database.SignalDatabase$Companion.messages(Unknown Source)
	at org.thoughtcrime.securesms.ratelimit.RateLimitUtil.retryAllRateLimitedMessages(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$16(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$eNfYvIO2AO6mJZ0DISmlwCfyFGk(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-11: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$20(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$vJQILrnvhq7nONjXPvp5XU76h7M(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-10: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue$default(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-8: java.lang.ExceptionInInitializerError
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)
Caused by: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.service.webrtc.AndroidTelecomUtil.<clinit>(Unknown Source)
	... 5 more

droid-crash: uncaught on signal-bounded-12: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies._networkModule$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$pxpzBTm5PLzdm2jssFpJ9TfmhmY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at org.signal.core.util.ResettableLazy.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getNetworkModule(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getSignalServiceNetworkAccess(Unknown Source)
	at org.thoughtcrime.securesms.jobs.CheckServiceReachabilityJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.CheckServiceReachabilityJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-13: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.story(Unknown Source)
	at org.thoughtcrime.securesms.jobs.StoryOnboardingDownloadJob$Companion.enqueueIfNeeded(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda61.run(Unknown Source)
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
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$21(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$ftK5CLABFY1uXUZ4uqJtd3sDdK4(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-16: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupV2UpdateSelfProfileKeyJob.enqueueForGroupsIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-17: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.recipientCache_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$6a5u_QMf5D_mHcNbSWp7Xk8uW7w(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getRecipientCache(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$23(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$YcF0ICmGcsz5qHRqoeYjdPUWUuo(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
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
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$22(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$9vdLg5PZfcYbYkD71EW7d3C6lbM(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-20: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupRingCleanupJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupRingCleanupJob.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-15: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.LinkedDeviceInactiveCheckJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.LinkedDeviceInactiveCheckJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-18: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshAttributesJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-19: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.AccountConsistencyWorkerJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.AccountConsistencyWorkerJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.database.SignalDatabase$Companion.threads(Unknown Source)
	at org.thoughtcrime.securesms.jobs.DeleteThreadMessagesJob$Companion$enqueuePending$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@1bbe20f9, Dispatchers.Default]

droid-crash: uncaught on signal-bounded-24: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.unreadReminderManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$hIXjJO9UeCBiUK_FUw3RWsDJ4VY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getUnreadReminderManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$26(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$DWO9eS3Y6Ek5youd0qinwRuStKA(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda9.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-23: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.pinnedMessageManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$y5_Yc3uGboGhX0FIM4QgTQI2fdQ(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getPinnedMessageManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$25(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$TU9lTjp0NUGv3_1e3T_DFvbMiHg(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda9.run(Unknown Source)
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
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$27(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$HXjVueCJZw5LC_LDwMEXRH7_Kt8(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda9.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-22: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RestoreOptimizedMediaJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RestoreOptimizedMediaJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda9.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

D/ProfileInstaller: Installing profile for org.thoughtcrime.securesms
```
