SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.setFadingEdgeLength()
- android.app.PendingIntent.getActivities()
- BitmapFactory.decodeResource on a non-image drawable
- view class TableLayout
- view class TableRow

## Smoothness
- idle layouts: 62 in 1 s (2294 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 123 views measured
- one-view relayout: 0.30 ms, 44 views measured
- idle layout requested by (62x): View.setPadding < ActionMenuItemView.setPadding < ActionMenuView.onMeasureExactFormat < ActionMenuView.onMeasure < View.measure

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.mendhak.gpslogger density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppSettings: onCreate:-1 - SLF4J logging configured

D/AppSettings: onCreate:-1 - EventBus configured

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/GpsMainActivity: populateProfilesList:-1 - Current profile:Default Profile

droid-missing: android.view.View.setFadingEdgeLength()
D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_COARSE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_FINE_LOCATION : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.POST_NOTIFICATIONS : true

D/Systems: hasUserGrantedPermission:-1 - Permission android.permission.ACCESS_BACKGROUND_LOCATION : true

D/Systems: hasUserGrantedAllNecessaryPermissions:-1 - Permission ignore battery optimization : true

D/GpsMainActivity: onCreate:-1 - Permission check - OK

droid-missing: android.app.PendingIntent.getActivities()
droid-missing: BitmapFactory.decodeResource on a non-image drawable
droid-missing: view class TableLayout
droid-missing: view class TableRow
droid-crash: start com.mendhak.gpslogger.GpsMainActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is null
	at com.mendhak.gpslogger.ui.fragments.display.GpsSimpleViewFragment.setImageTooltips(Unknown Source)
	at com.mendhak.gpslogger.ui.fragments.display.GpsSimpleViewFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at com.mendhak.gpslogger.GpsMainActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/GpsMainActivity: onServiceConnected:-1 - Connected to GPSLoggingService from MainActivity

droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is null
	at com.mendhak.gpslogger.ui.fragments.display.GpsSimpleViewFragment.setImageTooltips(Unknown Source)
	at com.mendhak.gpslogger.ui.fragments.display.GpsSimpleViewFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager$5.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.mendhak.gpslogger
```
