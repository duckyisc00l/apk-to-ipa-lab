# Android-lite: TrailSense

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 326 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: 2 dex files -> 6768 classes
ctorfix: 172 interface-method calls fixed in 100 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 964 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 247 with too small a max stack
ctorfix: 970 constructors put back in 923 classes
app classes: 6893 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 50
compat: 29 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 109 files from the APK added to app.jar
coverage: 99.2% (64153 of 64659 framework uses), 89 missing classes, 108 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (29)
- android.app.ApplicationExitInfo (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.print.PrintDocumentInfo$Builder (13)
- android.graphics.pdf.PdfRenderer$Page (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.app.Notification$ProgressStyle (11)
- android.media.MediaDrm (11)
- android.print.PrintAttributes$Builder (9)
- android.service.quicksettings.TileService (9)
- android.telephony.CellInfo (9)
- android.location.GnssStatus (8)
- android.media.EncoderProfiles (8)
- android.service.quicksettings.Tile (8)
- android.print.PrintDocumentAdapter$LayoutResultCallback (7)
- android.graphics.pdf.PdfRenderer (6)
- android.hardware.camera2.CameraExtensionSession (6)
- android.print.PrintDocumentAdapter$WriteResultCallback (6)
- android.graphics.PathDashPathEffect$Style (5)
- android.graphics.pdf.PdfDocument (5)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
verify: 0 of 37661 app methods have code the JVM cannot map
autostub: 110 classes generated (151 overrides inherited from the runtime), 106 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 17 views measured
- one-view relayout: 0.30 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kylecorry.trail_sense density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/TrailSenseApplication: App started
I/PreferenceMigrator: Migrating preferences from version 0 to 40
D/WM-SystemJobScheduler: Scheduling work ID e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764, generation=0)
E/WM-WorkerFactory: Could not instantiate com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at gj4.i(Unknown Source)
	at ph5.e(Unknown Source)
	at nh5.s(Unknown Source)
	at nh5.e(Unknown Source)
	at ga0.c0(Unknown Source)
	at tk2.c0(Unknown Source)
	at nh5.s(Unknown Source)
	at nh5.e(Unknown Source)
	at ri.s(Unknown Source)
	at so.j(Unknown Source)
	at t01.run(Unknown Source)
	at uq1.a(Unknown Source)
	at uq1.run(Unknown Source)
	at cp4.run(Unknown Source)
	at jp0.run(Unknown Source)
Caused by: java.lang.IllegalStateException: No service registered for ci4

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
