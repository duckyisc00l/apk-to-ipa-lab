# Android-lite: TrailSenseL

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 326 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 6768 classes
ctorfix: 172 interface-method calls fixed in 100 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 964 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4607 shared return tails copied onto their paths in 1095 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 245 with too small a max stack, 486 new arrays given a slot of their own
ctorfix: 970 constructors put back in 923 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 6893 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 50
compat: 29 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 109 files from the APK added to app.jar
coverage: 99.3% (64230 of 64659 framework uses), 80 missing classes, 90 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7537 classes, 37661 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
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
- android.print.PrintAttributes$MediaSize (5)
verify: 0 of 37661 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.0M for both iPhone and Simulator)
autostub: 97 classes generated (146 overrides inherited from the runtime), 88 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- ImageView.setImageIcon

## Smoothness
- idle layouts: 0 in 1 s (4 views measured)
- idle main thread: longest task 236 ms, 1 over 16 ms
- full relayout: 0.4 ms, 17 views measured
- one-view relayout: 0.36 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 1dd9c9e9-d8d8-4dd6-a198-52f6af035586
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-SystemJobScheduler: Scheduling work ID 848b68ff-4984-4120-a726-cb253695bc6c (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 848b68ff-4984-4120-a726-cb253695bc6c
D/WM-Processor: Work WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0) is already enqueued for processing
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0) is already enqueued for processing
I/RepoCleanupWorker: Cleaned up repositories in 21ms with 0 failures
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
D/WM-Processor: yq3 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 executed; reschedule = false
D/WM-SystemJobService: 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 1dd9c9e9-d8d8-4dd6-a198-52f6af035586
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=848b68ff-4984-4120-a726-cb253695bc6c, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 848b68ff-4984-4120-a726-cb253695bc6c executed; reschedule = false
D/WM-SystemJobService: 848b68ff-4984-4120-a726-cb253695bc6c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 848b68ff-4984-4120-a726-cb253695bc6c
D/WM-SystemJobScheduler: Scheduling work ID 848b68ff-4984-4120-a726-cb253695bc6c (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 206 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 101 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 235 ms

## Not covered yet: Android parts the app called while running (calls)
- ImageView.setImageIcon (1)
native code folders in the APK: arm64-v8a (4 files),armeabi-v7a (4 files),x86 (4 files),x86_64 (4 files)
download sha1 ab7ccaf06f8abf904d0ba1fed8632f0f821ee39a, sha256 e3d135c67a349c8c784f4e7d13317546b019886cddb10ea8a1e63e59f6fb92f2
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: EF:5B:26:9B:EF:64:71:92:FE:8E:7B:5D:A3:37:0E:F6:9A:81:61:9C
signer SHA256: AF:A3:19:DC:E2:2C:6A:8F:B3:E4:D8:52:A2:C0:DF:6C:07:CF:99:5D:AB:2F:78:33:1E:4B:C5:B5:DD:48:BF:AF
java library: 4 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 97 classes generated (146 overrides inherited from the runtime), 88 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Trail Sense 8.3.1 (150), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: widgets share
reach: 39392 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated datastore_shared_counter image_processing_util_jni renderscript-toolkit surface_util_jni for MobiVM (5 archives per target)
    libdatastore_shared_counter.so: code 23 KB, data 20 KB, 23 pointers, 11 exports, ADRP re-aimed 29, canary loads 2, thread pointer stubs 0, unwind table fixes 0
    libimage_processing_util_jni.so: code 28 KB, data 17 KB, 61 pointers, 8 exports, ADRP re-aimed 96, canary loads 0, thread pointer stubs 12, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 5
    librenderscript-toolkit.so: code 519 KB, data 44 KB, 2291 pointers, 968 exports, ADRP re-aimed 686, canary loads 0, thread pointer stubs 84, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 12
    libsurface_util_jni.so: code 2 KB, data 4 KB, 12 pointers, 1 exports, ADRP re-aimed 10, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    imports: 103 bound (70 shim), 0 missing
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2803 (no earlier build here)
Simulator build: exit 0 in 246 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 0 of 2803 (no earlier build here)
