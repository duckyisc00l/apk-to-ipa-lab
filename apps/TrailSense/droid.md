# Android-lite: TrailSense

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 326 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: 2 dex files -> 6768 classes
ctorfix: 172 interface-method calls fixed in 100 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 964 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4607 shared return tails copied onto their paths in 1095 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 245 with too small a max stack, 486 new arrays given a slot of their own
ctorfix: 970 constructors put back in 923 classes
app classes: 6893 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 50
compat: 29 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 109 files from the APK added to app.jar
coverage: 99.3% (64195 of 64659 framework uses), 82 missing classes, 94 missing members
type limit: already in MobiVM's compiler
sootcheck: 7537 classes, 37661 methods read, 0 MobiVM can't read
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
lx: translated and assembled on Linux (2.0M for both iPhone and Simulator)
autostub: 100 classes generated (146 overrides inherited from the runtime), 92 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.graphics.BitmapRegionDecoder.newInstance()
- ImageView.setImageIcon

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-11: java.util.NoSuchElementException: List is empty.
- droid-crash: uncaught on DefaultDispatcher-worker-12: java.util.NoSuchElementException: List is empty.

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 19 views measured
- one-view relayout: 0.27 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 1.8 ms, worst 1.8 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID b9372ac0-9190-4cb1-88d4-6d2edbfc1409 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for b9372ac0-9190-4cb1-88d4-6d2edbfc1409
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-SystemJobScheduler: Scheduling work ID 252054fb-c67c-49da-a18e-fe2b82effbfb (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 252054fb-c67c-49da-a18e-fe2b82effbfb
D/WM-Processor: Work WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0) is already enqueued for processing
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0) is already enqueued for processing

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.BitmapRegionDecoder.newInstance() (1)
- ImageView.setImageIcon (1)

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-12: java.util.NoSuchElementException: List is empty. (2)
- uncaught on DefaultDispatcher-worker-11: java.util.NoSuchElementException: List is empty. (2)
