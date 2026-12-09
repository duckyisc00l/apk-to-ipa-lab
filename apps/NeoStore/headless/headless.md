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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.fdroid density 3.0 screen 1170x2289
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at rikka.shizuku.SystemServiceHelper.<clinit>(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null
	at rikka.shizuku.SystemServiceHelper.getSystemService(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 44 definitions in 0.351 ms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchFieldError: unsafe
	at com.machiav3lli.fdroid.NeoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.machiav3lli.fdroid.NeoActivity: coil3.network.HttpException: lateinit property preferences has not been initialized
	at com.machiav3lli.fdroid.data.content.Preferences.get(Unknown Source)
	at com.machiav3lli.fdroid.NeoApp$Companion.wrap(Unknown Source)
	at com.machiav3lli.fdroid.NeoActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: 'void org.slf4j.MDC.closeFinally(java.lang.AutoCloseable, java.lang.Throwable)'
	at okio.FileMetadata.onCreate(Unknown Source)
	at androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.innerGetDatabase(Unknown Source)
	at androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.getSupportDatabase(Unknown Source)
	at androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper.getWritableDatabase(Unknown Source)
	at androidx.room.RoomRawQuery.open(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at androidx.room.coroutines.PassthroughConnectionPool.useConnection(Unknown Source)
	at androidx.room.RoomDatabase.useConnection(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1.invokeSuspend(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1.invoke(Unknown Source)
	at kotlin.ranges.RangesKt.startUndispatched(Unknown Source)
	at kotlinx.coroutines.DelayKt.withContext(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1.invokeSuspend(Unknown Source)
	at androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1.invoke(Unknown Source)
	at androidx.work.ListenableFutureKt$launchFuture$1$2.invokeSuspend(Unknown Source)
	at androidx.work.ListenableFutureKt$launchFuture$1$2.invoke(Unknown Source)
	at kotlinx.coroutines.AbstractCoroutine.start(Unknown Source)
	at kotlinx.coroutines.DelayKt.launch(Unknown Source)
	at com.machiav3lli.fdroid.NeoActivity$onCreate$1$3$2$1$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.EventLoopImplBase.processNextEvent(Unknown Source)
	at kotlinx.coroutines.AwaitKt.runBlockingK(Unknown Source)
	at coil3.decode.DecodeUtils.runBlockingUninterruptible(Unknown Source)
	at SwordKt.performBlocking(Unknown Source)
	at androidx.work.impl.utils.ForceStopRunnable.forceStopRunnable(Unknown Source)
	at androidx.work.impl.utils.ForceStopRunnable.run(Unknown Source)
	at androidx.work.impl.ToContinuation.run$androidx$work$impl$utils$SerialExecutorImpl$Task(Unknown Source)
	at androidx.work.impl.ToContinuation.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: 'kotlinx.coroutines.channels.BufferedChannel org.slf4j.MDC.Channel$default(int, int, kotlinx.coroutines.channels.BufferOverflow)'
	at kotlinx.coroutines.flow.internal.ChannelFlow.produceImpl(Unknown Source)
	at coil3.RealImageLoader$execute$2.invokeSuspend(Unknown Source)
	at coil3.RealImageLoader$execute$2.invoke(Unknown Source)
	at kotlin.ranges.RangesKt.startUndispatched(Unknown Source)
	at kotlinx.coroutines.AwaitKt.coroutineScope(Unknown Source)
	at kotlinx.coroutines.flow.internal.ChannelFlow.collect(Unknown Source)
	at kotlinx.coroutines.flow.internal.ChannelFlowOperator.collect(Unknown Source)
	at kotlinx.coroutines.flow.DistinctFlowImpl.collect(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1.collect(Unknown Source)
	at io.ktor.client.engine.okhttp.OkHttpEngine$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at androidx.work.impl.ToContinuation.run$androidx$work$impl$utils$SerialExecutorImpl$Task(Unknown Source)
	at androidx.work.impl.ToContinuation.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@26cc54f, androidx.work.impl.utils.SerialExecutorImpl@6a6ed07f]

D/ProfileInstaller: Installing profile for com.machiav3lli.fdroid
```
