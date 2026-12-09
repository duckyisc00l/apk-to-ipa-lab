# Android-lite: GPSLogger

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 9871 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9871 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 6 without helper, 29 classes absent from the rt
java resources: 98 files from the APK added to app.jar
coverage: 98.7% (42084 of 42619 framework uses), 38 missing classes, 287 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.app.SearchableInfo (17)
- android.transition.TransitionSet (17)
- android.widget.TimePicker (12)
- android.widget.DatePicker (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.view.KeyCharacterMap (6)
- android.location.GnssStatus$Callback (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.text.PrecomputedText (3)
- android.view.ContentInfo (3)
- android.view.ViewAnimationUtils (3)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.location.GnssStatus (2)
autostub: 55 classes generated (49 overrides inherited from the runtime), 263 members added

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- view class TableRow (2)
- view class TableLayout (2)
- android.view.View.setFadingEdgeLength() (2)
- android.app.PendingIntent.getActivities() (2)
- BitmapFactory.decodeResource on a non-image drawable (2)

## Errors the runtime caught (the app kept going)
- start com.mendhak.gpslogger.GpsMainActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "androi (2)
- Handler: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnClickListener(android.view.View$OnClickListener)" because the return value of "android.view.View.findViewById(int)" is nu (1)
