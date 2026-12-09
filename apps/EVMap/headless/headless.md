SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 43 views measured
- one-view relayout: 0.49 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID a8b8dee4-a9cd-4110-9f7c-9ed408b50ceaJob ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: a8b8dee4-a9cd-4110-9f7c-9ed408b50cea}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID e42e509d-4cdd-4ab8-97ac-048412c762f6Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: a8b8dee4-a9cd-4110-9f7c-9ed408b50cea}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: e42e509d-4cdd-4ab8-97ac-048412c762f6}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start net.vonforst.evmap.MapsActivity: android.view.InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:224)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at net.vonforst.evmap.databinding.FragmentMapBinding.inflate(Unknown Source)
	at net.vonforst.evmap.fragment.MapFragment.onCreateView(Unknown Source)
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
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file
	at android.content.res.Resources.lab$parser(Resources.java:110)
	at android.content.res.Resources.getXml(Resources.java:114)
	at androidx.core.content.res.ResourcesCompat.inflateColorStateList(Unknown Source)
	at androidx.core.content.res.ResourcesCompat.getColorStateList(Unknown Source)
	at androidx.core.content.ContextCompat.getColorStateList(Unknown Source)
	at androidx.appcompat.content.res.AppCompatResources.getColorStateList(Unknown Source)
	at androidx.appcompat.widget.TintTypedArray.getColorStateList(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageHelper.loadFromAttributes(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageView.<init>(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageView.<init>(Unknown Source)
	at androidx.appcompat.app.AppCompatViewInflater.createImageView(Unknown Source)
	at androidx.appcompat.app.AppCompatViewInflater.createView(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.createView(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.onCreateView(Unknown Source)
	at android.view.LayoutInflater$Merger.onCreateView(LayoutInflater.java:61)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:218)
	... 36 more

droid-missing: android.view.View.invalidateOutline()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: Handler: android.view.InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:224)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at net.vonforst.evmap.databinding.FragmentMapBinding.inflate(Unknown Source)
	at net.vonforst.evmap.fragment.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.activityCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager$5.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file
	at android.content.res.Resources.lab$parser(Resources.java:110)
	at android.content.res.Resources.getXml(Resources.java:114)
	at androidx.core.content.res.ResourcesCompat.inflateColorStateList(Unknown Source)
	at androidx.core.content.res.ResourcesCompat.getColorStateList(Unknown Source)
	at androidx.core.content.ContextCompat.getColorStateList(Unknown Source)
	at androidx.appcompat.content.res.AppCompatResources.getColorStateList(Unknown Source)
	at androidx.appcompat.widget.TintTypedArray.getColorStateList(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageHelper.loadFromAttributes(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageView.<init>(Unknown Source)
	at androidx.appcompat.widget.AppCompatImageView.<init>(Unknown Source)
	at androidx.appcompat.app.AppCompatViewInflater.createImageView(Unknown Source)
	at androidx.appcompat.app.AppCompatViewInflater.createView(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.createView(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.onCreateView(Unknown Source)
	at android.view.LayoutInflater$Merger.onCreateView(LayoutInflater.java:61)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:218)
	... 28 more

D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a8b8dee4-a9cd-4110-9f7c-9ed408b50cea, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e42e509d-4cdd-4ab8-97ac-048412c762f6, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a8b8dee4-a9cd-4110-9f7c-9ed408b50cea, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e42e509d-4cdd-4ab8-97ac-048412c762f6, generation=0)
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.CleanupCacheWorker
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.UpdateFullDownloadWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e42e509d-4cdd-4ab8-97ac-048412c762f6, tags={ net.vonforst.evmap.storage.UpdateFullDownloadWorker } ]
E/WM-WorkerWrapper: Work [ id=a8b8dee4-a9cd-4110-9f7c-9ed408b50cea, tags={ net.vonforst.evmap.storage.CleanupCacheWorker } ] failed because it threw an exception/error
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

D/WM-Processor: Processor e42e509d-4cdd-4ab8-97ac-048412c762f6 executed; reschedule = false
D/WM-SystemJobService: e42e509d-4cdd-4ab8-97ac-048412c762f6 executed on JobScheduler
D/WM-Processor: Processor a8b8dee4-a9cd-4110-9f7c-9ed408b50cea executed; reschedule = false
D/WM-SystemJobService: a8b8dee4-a9cd-4110-9f7c-9ed408b50cea executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e42e509d-4cdd-4ab8-97ac-048412c762f6
D/WM-SystemJobScheduler: Scheduling work ID e42e509d-4cdd-4ab8-97ac-048412c762f6Job ID 1
D/WM-GreedyScheduler: Cancelling work ID a8b8dee4-a9cd-4110-9f7c-9ed408b50cea
D/ProfileInstaller: Installing profile for net.vonforst.evmap
```
