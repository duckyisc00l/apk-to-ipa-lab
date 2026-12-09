SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.pm.PackageManager.getInstalledPackages()
- android.system.Os.gettid()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 5 ms, 0 over 16 ms
- full relayout: 0.4 ms, 44 views measured
- one-view relayout: 0.20 ms, 26 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.looker.droidify density 3.0 screen 1170x2289
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at rikka.shizuku.SystemServiceHelper.<clinit>(Unknown Source)
	at rikka.sui.Sui.init(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null
	at rikka.sui.Sui.init(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Miui: Unable to use SystemProperties.get()
java.lang.ClassNotFoundException: android.os.SystemProperties
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at com.looker.droidify.utility.common.device.Miui.getSystemProperty(Unknown Source)
	at com.looker.droidify.sync.v2.model.RepoV2$$ExternalSyntheticLambda5.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at okio.Path$Companion.getDefault(Unknown Source)
	at com.looker.droidify.datastore.Settings.<init>(Unknown Source)
	at com.looker.droidify.datastore.SettingsSerializer.<clinit>(Unknown Source)
	at com.looker.droidify.DaggerDroidify_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.looker.droidify.DaggerDroidify_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.looker.droidify.DaggerDroidify_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.looker.droidify.Droidify.onCreate$com$looker$droidify$Hilt_Droidify(Unknown Source)
	at com.looker.droidify.Droidify.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.content.pm.PackageManager.getInstalledPackages()
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/CleanUpWorker: Periodic work enqueued with duration: 12h
D/WM-SystemJobScheduler: Scheduling work ID 790463ea-96c2-4fdf-b0af-e6ea76369e3bJob ID 0
D/WM-GreedyScheduler: Starting work for 790463ea-96c2-4fdf-b0af-e6ea76369e3b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=790463ea-96c2-4fdf-b0af-e6ea76369e3b, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid-missing: android.system.Os.gettid()
droid-crash: start com.looker.droidify.MainActivity: android.content.res.Resources$NotFoundException: Resource ID #0x0
	at android.content.res.Resources.name(Resources.java:34)
	at android.content.res.Resources.getValue(Resources.java:94)
	at androidx.appcompat.widget.ResourceManagerInternal.createDrawableIfNeeded(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at androidx.tracing.Trace.getDrawable(Unknown Source)
	at androidx.room.Room.getDrawableCompat(Unknown Source)
	at androidx.room.Room.getDrawableFromAttr(Unknown Source)
	at com.looker.droidify.widget.DividerItemDecoration.<init>(Unknown Source)
	at com.looker.droidify.ui.tabsFragment.TabsFragment.onViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment$$ExternalSyntheticLambda4.run(Unknown Source)
	at androidx.room.RoomRawQuery.trace(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.dispatchStateChange(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart$androidx$fragment$app$FragmentActivity(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-SystemJobScheduler: Scheduling work ID 34999b9b-c246-43be-9b2e-0bc1ab6f64d4Job ID 1
D/WM-GreedyScheduler: Starting work for 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/WM-SystemJobScheduler: Scheduling work ID b7272691-2f24-4520-b617-71d248b7c682Job ID 2
D/WM-GreedyScheduler: Starting work for b7272691-2f24-4520-b617-71d248b7c682
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=34999b9b-c246-43be-9b2e-0bc1ab6f64d4, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b7272691-2f24-4520-b617-71d248b7c682, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=790463ea-96c2-4fdf-b0af-e6ea76369e3b, generation=0)
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.CleanUpWorker
I/CleanUpWorker: doWork: Started Cleanup
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=34999b9b-c246-43be-9b2e-0bc1ab6f64d4, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b7272691-2f24-4520-b617-71d248b7c682, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=790463ea-96c2-4fdf-b0af-e6ea76369e3b, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.RBLogWorker
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.DownloadStatsWorker
D/WM-Processor: Processor cancelling 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/WM-Processor: WorkerWrapper interrupted for 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/WM-GreedyScheduler: Cancelling work ID 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/DownloadStatsWorker: Fetching 25 monthly files
I/DownloadStatsWorker: Downloading 2024-12.json
I/DownloadStatsWorker: Downloading 2025-01.json
D/WM-SystemJobScheduler: Scheduling work ID dec07ca3-7308-46fa-bf72-aa3e2c427dd5Job ID 3
D/WM-GreedyScheduler: Starting work for dec07ca3-7308-46fa-bf72-aa3e2c427dd5
D/WM-Processor: Processor cancelling b7272691-2f24-4520-b617-71d248b7c682
D/WM-Processor: WorkerWrapper interrupted for b7272691-2f24-4520-b617-71d248b7c682
D/WM-GreedyScheduler: Cancelling work ID b7272691-2f24-4520-b617-71d248b7c682
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dec07ca3-7308-46fa-bf72-aa3e2c427dd5, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 9bbe27e3-d09d-4902-bddb-cdef550e2c3fJob ID 4
D/WM-GreedyScheduler: Starting work for 9bbe27e3-d09d-4902-bddb-cdef550e2c3f
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=34999b9b-c246-43be-9b2e-0bc1ab6f64d4, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=b7272691-2f24-4520-b617-71d248b7c682, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=790463ea-96c2-4fdf-b0af-e6ea76369e3b, tags={ com.looker.droidify.work.CleanUpWorker } ]
D/WM-StopWorkRunnable: StopWorkRunnable for 34999b9b-c246-43be-9b2e-0bc1ab6f64d4; Processor.stopWork = false
I/WM-WorkerWrapper: Work [ id=34999b9b-c246-43be-9b2e-0bc1ab6f64d4, tags={ com.looker.droidify.work.RBLogWorker } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.utils.EnqueueUtilsKt.cancel(Unknown Source)
	at androidx.work.WorkerKt$$ExternalSyntheticLambda2.run(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.processContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueue(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.work.OperationKt$$ExternalSyntheticLambda0.run(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run$androidx$work$impl$utils$SerialExecutorImpl$Task(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for 34999b9b-c246-43be-9b2e-0bc1ab6f64d4 is null ; not doing any work
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=dec07ca3-7308-46fa-bf72-aa3e2c427dd5, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for b7272691-2f24-4520-b617-71d248b7c682; Processor.stopWork = false
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9bbe27e3-d09d-4902-bddb-cdef550e2c3f, generation=0)
D/WM-SystemJobService: 34999b9b-c246-43be-9b2e-0bc1ab6f64d4 executed on JobScheduler
D/WM-SystemJobService: b7272691-2f24-4520-b617-71d248b7c682 executed on JobScheduler
D/WM-Processor: Processor 790463ea-96c2-4fdf-b0af-e6ea76369e3b executed; reschedule = false
D/WM-SystemJobService: 790463ea-96c2-4fdf-b0af-e6ea76369e3b executed on JobScheduler
D/WM-Processor: Processor 34999b9b-c246-43be-9b2e-0bc1ab6f64d4 executed; reschedule = false
D/WM-SystemJobService: 34999b9b-c246-43be-9b2e-0bc1ab6f64d4 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=dec07ca3-7308-46fa-bf72-aa3e2c427dd5, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Work [ id=b7272691-2f24-4520-b617-71d248b7c682, tags={ com.looker.droidify.work.DownloadStatsWorker } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.utils.EnqueueUtilsKt.cancel(Unknown Source)
	at androidx.work.WorkerKt$$ExternalSyntheticLambda2.run(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.processContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueue(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.work.OperationKt$$ExternalSyntheticLambda0.run(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run$androidx$work$impl$utils$SerialExecutorImpl$Task(Unknown Source)
	at androidx.core.app.ActivityRecreator$1.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for b7272691-2f24-4520-b617-71d248b7c682 is null ; not doing any work
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9bbe27e3-d09d-4902-bddb-cdef550e2c3f, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9bbe27e3-d09d-4902-bddb-cdef550e2c3f, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/WM-SystemJobScheduler: Scheduling work ID 790463ea-96c2-4fdf-b0af-e6ea76369e3bJob ID 0
D/WM-GreedyScheduler: Cancelling work ID b7272691-2f24-4520-b617-71d248b7c682
D/WM-GreedyScheduler: Cancelling work ID 790463ea-96c2-4fdf-b0af-e6ea76369e3b
D/WM-GreedyScheduler: Cancelling work ID 34999b9b-c246-43be-9b2e-0bc1ab6f64d4
D/WM-Processor: Processor b7272691-2f24-4520-b617-71d248b7c682 executed; reschedule = false
D/WM-SystemJobService: b7272691-2f24-4520-b617-71d248b7c682 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.RBLogWorker
D/WM-GreedyScheduler: Cancelling work ID b7272691-2f24-4520-b617-71d248b7c682
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.DownloadStatsWorker
I/WM-Processor: Moving WorkSpec (9bbe27e3-d09d-4902-bddb-cdef550e2c3f) to the foreground
D/DownloadStatsWorker: Fetching 25 monthly files
I/DownloadStatsWorker: Downloading 2025-01.json
I/DownloadStatsWorker: Downloading 2024-12.json
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 9bbe27e3-d09d-4902-bddb-cdef550e2c3f, notificationType :1)
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 9bbe27e3-d09d-4902-bddb-cdef550e2c3f, notificationType :1)
I/DownloadStatsWorker: Downloaded 2024-12.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9777")
I/DownloadStatsWorker: Processing 2024-12.json
D/DownloadStatsWorker: Processed updated file: 2024-12.json
I/DownloadStatsWorker: Downloading 2025-02.json
I/DownloadStatsWorker: Downloaded 2025-01.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c17")
I/DownloadStatsWorker: Processing 2025-01.json
D/DownloadStatsWorker: Processed updated file: 2025-01.json
I/DownloadStatsWorker: Downloading 2025-03.json
I/DownloadStatsWorker: Downloaded 2025-02.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c71")
I/DownloadStatsWorker: Processing 2025-02.json
D/DownloadStatsWorker: Processed updated file: 2025-02.json
I/DownloadStatsWorker: Downloading 2025-04.json
I/DownloadStatsWorker: Downloaded 2025-03.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-a266")
I/DownloadStatsWorker: Processing 2025-03.json
D/DownloadStatsWorker: Processed updated file: 2025-03.json
I/DownloadStatsWorker: Downloading 2025-05.json
I/DownloadStatsWorker: Downloaded 2025-04.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a36b")
I/DownloadStatsWorker: Processing 2025-04.json
D/DownloadStatsWorker: Processed updated file: 2025-04.json
I/DownloadStatsWorker: Downloading 2025-06.json
I/DownloadStatsWorker: Downloaded 2025-05.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a5d5")
I/DownloadStatsWorker: Processing 2025-05.json
D/DownloadStatsWorker: Processed updated file: 2025-05.json
I/DownloadStatsWorker: Downloading 2025-07.json
I/DownloadStatsWorker: Downloaded 2025-06.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a59c")
I/DownloadStatsWorker: Processing 2025-06.json
D/DownloadStatsWorker: Processed updated file: 2025-06.json
I/DownloadStatsWorker: Downloading 2025-08.json
I/DownloadStatsWorker: Downloaded 2025-07.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a739")
I/DownloadStatsWorker: Processing 2025-07.json
D/DownloadStatsWorker: Processed updated file: 2025-07.json
I/DownloadStatsWorker: Downloading 2025-09.json
I/DownloadStatsWorker: Downloaded 2025-08.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a767")
I/DownloadStatsWorker: Processing 2025-08.json
D/DownloadStatsWorker: Processed updated file: 2025-08.json
I/DownloadStatsWorker: Downloading 2025-10.json
I/DownloadStatsWorker: Downloaded 2025-09.json with Success(statusCode=200, lastModified=Wed Oct 29 23:00:13 UTC 2025, etag="69029c7d-a574")
I/DownloadStatsWorker: Processing 2025-09.json
D/DownloadStatsWorker: Processed updated file: 2025-09.json
I/DownloadStatsWorker: Downloading 2025-11.json
I/DownloadStatsWorker: Downloaded 2025-10.json with Success(statusCode=200, lastModified=Thu Dec 04 23:00:10 UTC 2025, etag="6932127a-a5f1")
I/DownloadStatsWorker: Processing 2025-10.json
D/DownloadStatsWorker: Processed updated file: 2025-10.json
I/DownloadStatsWorker: Downloading 2025-12.json
I/DownloadStatsWorker: Downloaded 2025-11.json with Success(statusCode=200, lastModified=Mon Dec 08 23:00:16 UTC 2025, etag="69375880-a462")
I/DownloadStatsWorker: Processing 2025-11.json
D/DownloadStatsWorker: Processed updated file: 2025-11.json
I/DownloadStatsWorker: Downloading 2026-01.json
I/DownloadStatsWorker: Downloaded 2025-12.json with Success(statusCode=200, lastModified=Mon Jan 05 23:00:11 UTC 2026, etag="695c427b-a1e9")
I/DownloadStatsWorker: Processing 2025-12.json
D/DownloadStatsWorker: Processed updated file: 2025-12.json
I/DownloadStatsWorker: Downloading 2026-02.json
I/DownloadStatsWorker: Downloaded 2026-01.json with Success(statusCode=200, lastModified=Wed Feb 04 23:01:06 UTC 2026, etag="6983cfb2-a324")
I/DownloadStatsWorker: Processing 2026-01.json
D/DownloadStatsWorker: Processed updated file: 2026-01.json
I/DownloadStatsWorker: Downloading 2026-03.json
I/DownloadStatsWorker: Downloaded 2026-02.json with Success(statusCode=200, lastModified=Tue Mar 03 23:00:21 UTC 2026, etag="69a76805-a746")
I/DownloadStatsWorker: Processing 2026-02.json
D/DownloadStatsWorker: Processed updated file: 2026-02.json
I/DownloadStatsWorker: Downloading 2026-04.json
I/DownloadStatsWorker: Downloaded 2026-03.json with Success(statusCode=200, lastModified=Fri Apr 10 22:01:20 UTC 2026, etag="69d97330-aa65")
I/DownloadStatsWorker: Processing 2026-03.json
D/DownloadStatsWorker: Processed updated file: 2026-03.json
I/DownloadStatsWorker: Downloading 2026-05.json
I/DownloadStatsWorker: Downloaded 2026-04.json with Success(statusCode=200, lastModified=Mon May 04 22:02:56 UTC 2026, etag="69f91790-ac07")
I/DownloadStatsWorker: Processing 2026-04.json
D/DownloadStatsWorker: Processed updated file: 2026-04.json
I/DownloadStatsWorker: Downloading 2026-06.json
I/DownloadStatsWorker: Downloaded 2026-05.json with Success(statusCode=200, lastModified=Mon Jun 08 22:00:29 UTC 2026, etag="6a273b7d-abe1")
I/DownloadStatsWorker: Processing 2026-05.json
D/DownloadStatsWorker: Processed updated file: 2026-05.json
I/DownloadStatsWorker: Downloading 2026-07.json
I/DownloadStatsWorker: Downloaded 2026-06.json with Success(statusCode=200, lastModified=Mon Jul 06 22:01:20 UTC 2026, etag="6a4c25b0-af47")
I/DownloadStatsWorker: Processing 2026-06.json
I/DownloadStatsWorker: Downloaded 2026-07.json with Success(statusCode=200, lastModified=Mon Aug 03 22:00:44 UTC 2026, etag="6a710f8c-b02a")
I/DownloadStatsWorker: Processing 2026-07.json
D/DownloadStatsWorker: Processed updated file: 2026-06.json
I/DownloadStatsWorker: Downloading 2026-08.json
D/DownloadStatsWorker: Processed updated file: 2026-07.json
I/DownloadStatsWorker: Downloading 2026-09.json
I/DownloadStatsWorker: Downloaded 2026-08.json with Success(statusCode=200, lastModified=Mon Sep 07 22:00:51 UTC 2026, etag="6a9f3413-afa6")
I/DownloadStatsWorker: Processing 2026-08.json
D/DownloadStatsWorker: Processed updated file: 2026-08.json
I/DownloadStatsWorker: Downloading 2026-10.json
I/DownloadStatsWorker: Downloaded 2026-09.json with Success(statusCode=200, lastModified=Mon Oct 05 22:01:24 UTC 2026, etag="6ac41e34-aff4")
I/DownloadStatsWorker: Processing 2026-09.json
```
