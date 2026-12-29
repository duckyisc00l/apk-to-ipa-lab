SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'EVMap' -> nothing changed
- tap 'Welcome to EVMap' -> nothing changed
- tap 'Find electric vehicle chargers' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 50 views measured
- one-view relayout: 0.44 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 1.1 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID 3636acce-f309-4fc4-8e2f-01aa41a0c25dJob ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: 3636acce-f309-4fc4-8e2f-01aa41a0c25d}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID 12ac75f5-26b2-47ec-944d-a37f917bd2beJob ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 3636acce-f309-4fc4-8e2f-01aa41a0c25d}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: 12ac75f5-26b2-47ec-944d-a37f917bd2be}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at org.maplibre.android.utils.FontUtils.getDeviceFonts(Unknown Source)
	at org.maplibre.android.utils.FontUtils.extractValidFont(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.localIdeographFontFamily(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.createFromAttributes(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.createFromAttributes(Unknown Source)
	at com.car2go.maps.maplibre.MapView.initView(Unknown Source)
	at com.car2go.maps.maplibre.MapView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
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
	at android.app.Activity.lab$start(Activity.java:118)
	at android.app.Activity.performResume(Activity.java:124)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

I/Mbgl-FontUtils: Couldn't map font family for local ideograph, using sans-serif instead
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3636acce-f309-4fc4-8e2f-01aa41a0c25d, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=12ac75f5-26b2-47ec-944d-a37f917bd2be, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3636acce-f309-4fc4-8e2f-01aa41a0c25d, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=12ac75f5-26b2-47ec-944d-a37f917bd2be, generation=0)
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.CleanupCacheWorker
D/WM-WorkerWrapper: Starting work for net.vonforst.evmap.storage.UpdateFullDownloadWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=12ac75f5-26b2-47ec-944d-a37f917bd2be, tags={ net.vonforst.evmap.storage.UpdateFullDownloadWorker } ]
E/SQLiteDatabase: Couldn't mkdirs /tmp/wide/EVMap/out/headless/data/databases/evmap.db
D/WM-Processor: Processor 12ac75f5-26b2-47ec-944d-a37f917bd2be executed; reschedule = false
D/WM-SystemJobService: 12ac75f5-26b2-47ec-944d-a37f917bd2be executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 12ac75f5-26b2-47ec-944d-a37f917bd2be
D/WM-SystemJobScheduler: Scheduling work ID 12ac75f5-26b2-47ec-944d-a37f917bd2beJob ID 1
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3636acce-f309-4fc4-8e2f-01aa41a0c25d, tags={ net.vonforst.evmap.storage.CleanupCacheWorker } ]
D/WM-Processor: Processor 3636acce-f309-4fc4-8e2f-01aa41a0c25d executed; reschedule = false
D/WM-SystemJobService: 3636acce-f309-4fc4-8e2f-01aa41a0c25d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 3636acce-f309-4fc4-8e2f-01aa41a0c25d
D/WM-SystemJobScheduler: Scheduling work ID 3636acce-f309-4fc4-8e2f-01aa41a0c25dJob ID 0
D/ProfileInstaller: Installing profile for net.vonforst.evmap
```
