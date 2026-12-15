SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Exploring (taps on the app's screens)
- tap 'EVMap' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 33 views measured
- one-view relayout: 0.09 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.vonforst.evmap density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for net.vonforst.evmap, initializing...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID a7530a03-781c-4cff-9571-0ded86321959Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: a7530a03-781c-4cff-9571-0ded86321959}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID 481b3b50-d14e-4205-9e97-9f63c4bb9f38Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: a7530a03-781c-4cff-9571-0ded86321959}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: 481b3b50-d14e-4205-9e97-9f63c4bb9f38}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
E/Mbgl-LibraryLoader: Failed to load native shared library.
java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.maplibre.android.module.loader.LibraryLoaderProviderImpl$MultiBackendLibraryLoader.load(Unknown Source)
	at org.maplibre.android.LibraryLoader.load(Unknown Source)
	at org.maplibre.android.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at org.maplibre.android.net.ConnectivityReceiver.instance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at com.car2go.maps.maplibre.MapsConfiguration.initialize(Unknown Source)
	at com.car2go.maps.MapFactory.createMap(Unknown Source)
	at com.car2go.maps.MapFragment.createMap(Unknown Source)
	at com.car2go.maps.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:96)
	at android.app.Activity.performResume(Activity.java:102)
	at android.app.Activity.performCreate(Activity.java:89)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.maplibre.android.module.loader.LibraryLoaderProviderImpl$MultiBackendLibraryLoader.load(Unknown Source)
	at org.maplibre.android.LibraryLoader.load(Unknown Source)
	at org.maplibre.android.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at org.maplibre.android.net.ConnectivityReceiver.instance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at com.car2go.maps.maplibre.MapsConfiguration.initialize(Unknown Source)
	at com.car2go.maps.MapFactory.createMap(Unknown Source)
	at com.car2go.maps.MapFragment.createMap(Unknown Source)
	at com.car2go.maps.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:96)
	at android.app.Activity.performResume(Activity.java:102)
	at android.app.Activity.performCreate(Activity.java:89)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a7530a03-781c-4cff-9571-0ded86321959, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=481b3b50-d14e-4205-9e97-9f63c4bb9f38, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a7530a03-781c-4cff-9571-0ded86321959, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=481b3b50-d14e-4205-9e97-9f63c4bb9f38, generation=0)
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.CleanupCacheWorker
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.UpdateFullDownloadWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=481b3b50-d14e-4205-9e97-9f63c4bb9f38, tags={ net.vonforst.evmap.storage.UpdateFullDownloadWorker } ]
E/WM-WorkerWrapper: Work [ id=a7530a03-781c-4cff-9571-0ded86321959, tags={ net.vonforst.evmap.storage.CleanupCacheWorker } ] failed because it threw an exception/error
java.lang.UnsatisfiedLinkError: no android_spatialite in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.spatialite.database.SQLiteDatabase.<clinit>(Unknown Source)
	at org.spatialite.database.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at org.spatialite.database.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper$OpenHelper.getWritableSupportDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper.getWritableDatabase(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.connection$lambda$0(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.useConnection(Unknown Source)
	at androidx.room.RoomConnectionManager.useConnection(Unknown Source)
	at androidx.room.RoomDatabase.useConnection(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at androidx.room.TransactionExecutor.execute$lambda$1$lambda$0(Unknown Source)
	at androidx.room.TransactionExecutor$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-Processor: Processor 481b3b50-d14e-4205-9e97-9f63c4bb9f38 executed; reschedule = false
D/WM-SystemJobService: 481b3b50-d14e-4205-9e97-9f63c4bb9f38 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 481b3b50-d14e-4205-9e97-9f63c4bb9f38
D/WM-Processor: Processor a7530a03-781c-4cff-9571-0ded86321959 executed; reschedule = false
D/WM-SystemJobService: a7530a03-781c-4cff-9571-0ded86321959 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 481b3b50-d14e-4205-9e97-9f63c4bb9f38Job ID 1
D/WM-GreedyScheduler: Cancelling work ID a7530a03-781c-4cff-9571-0ded86321959
E/ACRA: ACRA caught a NoClassDefFoundError for net.vonforst.evmap
java.lang.NoClassDefFoundError: Could not initialize class org.spatialite.database.SQLiteDatabase
	at org.spatialite.database.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at org.spatialite.database.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper$OpenHelper.getWritableSupportDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper.getWritableDatabase(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.connection$lambda$0(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.useConnection(Unknown Source)
	at androidx.room.RoomConnectionManager.useConnection(Unknown Source)
	at androidx.room.RoomDatabase.useConnection(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2.invokeSuspend(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2.invoke(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2.invoke(Unknown Source)
	at androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1.invokeSuspend(Unknown Source)
	at androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1.invoke(Unknown Source)
	at androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1.invoke(Unknown Source)
	at kotlinx.coroutines.intrinsics.UndispatchedKt.startUndspatched(Unknown Source)
	at kotlinx.coroutines.intrinsics.UndispatchedKt.startUndispatchedOrReturn(Unknown Source)
	at kotlinx.coroutines.BuildersKt__Builders_commonKt.withContext(Unknown Source)
	at kotlinx.coroutines.BuildersKt.withContext(Unknown Source)
	at androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.EventLoopImplBase.processNextEvent(Unknown Source)
	at kotlinx.coroutines.BlockingCoroutine.joinBlocking(Unknown Source)
	at kotlinx.coroutines.BuildersKt__BuildersKt.runBlocking(Unknown Source)
	at kotlinx.coroutines.BuildersKt.runBlocking(Unknown Source)
	at androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1.run(Unknown Source)
	at androidx.room.TransactionExecutor.execute$lambda$1$lambda$0(Unknown Source)
	at androidx.room.TransactionExecutor$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@f1266c6, Dispatchers.Main.immediate]
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no android_spatialite in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "arch_disk_io_0"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.spatialite.database.SQLiteDatabase.<clinit>(Unknown Source)
	at org.spatialite.database.SQLiteOpenHelper.getDatabaseLocked(Unknown Source)
	at org.spatialite.database.SQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper$OpenHelper.getWritableSupportDatabase(Unknown Source)
	at co.anbora.labs.spatia.db.Helper.getWritableDatabase(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.sqlite.driver.SupportSQLiteDriver.open(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.connection$lambda$0(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.useConnection(Unknown Source)
	at androidx.room.RoomConnectionManager.useConnection(Unknown Source)
	at androidx.room.RoomDatabase.useConnection(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	... 5 more

W/ACRA: 
org.acra.collector.CollectorException: Error while retrieving LOGCAT data:Cannot run program "logcat": an iPhone app can't start other programs
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at org.acra.data.CrashReportDataFactory.collect$lambda$10$lambda$9(Unknown Source)
	at org.acra.data.CrashReportDataFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: Cannot run program "logcat": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_ProcessBuilder__start(Compat.java:233)
	at org.acra.collector.LogCatCollector.collectLogCat(Unknown Source)
	at org.acra.collector.LogCatCollector.collect(Unknown Source)
	... 8 more

E/ACRA: MemoryInfoCollector.meminfo could not retrieve data
java.io.IOException: Cannot run program "dumpsys": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at org.acra.collector.MemoryInfoCollector.collectMemInfo(Unknown Source)
	at org.acra.collector.MemoryInfoCollector.collect(Unknown Source)
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at org.acra.data.CrashReportDataFactory.collect$lambda$10$lambda$9(Unknown Source)
	at org.acra.data.CrashReportDataFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid: killProcess ignored (iPhone apps can't quit themselves)
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
E/ACRA: ACRA caught a CoroutinesInternalError for net.vonforst.evmap
kotlinx.coroutines.CoroutinesInternalError: Fatal exception in coroutines machinery for CancellableContinuation(DispatchedContinuation[Dispatchers.Main.immediate, Continuation at androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending(DBUtil.android.kt:97)@4faf104]){Cancelled}@5995851e. Please read KDoc to 'handleFatalException' method and report this incident to maintainers
	at kotlinx.coroutines.DispatchedTask.handleFatalException$kotlinx_coroutines_core(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:53)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@f1266c6, Dispatchers.Main.immediate]
Caused by: lab.droid.AppQuit: the app asked to quit (System.exit(10))

W/ACRA: 
org.acra.collector.CollectorException: Error while retrieving LOGCAT data:Cannot run program "logcat": an iPhone app can't start other programs
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at org.acra.data.CrashReportDataFactory.collect$lambda$10$lambda$9(Unknown Source)
	at org.acra.data.CrashReportDataFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: Cannot run program "logcat": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_ProcessBuilder__start(Compat.java:233)
	at org.acra.collector.LogCatCollector.collectLogCat(Unknown Source)
	at org.acra.collector.LogCatCollector.collect(Unknown Source)
	... 8 more

E/ACRA: MemoryInfoCollector.meminfo could not retrieve data
java.io.IOException: Cannot run program "dumpsys": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at org.acra.collector.MemoryInfoCollector.collectMemInfo(Unknown Source)
	at org.acra.collector.MemoryInfoCollector.collect(Unknown Source)
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at org.acra.data.CrashReportDataFactory.collect$lambda$10$lambda$9(Unknown Source)
	at org.acra.data.CrashReportDataFactory$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid: killProcess ignored (iPhone apps can't quit themselves)
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
D/ProfileInstaller: Installing profile for net.vonforst.evmap
```
