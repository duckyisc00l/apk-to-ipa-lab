# Android-lite: Notally

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 2129 classes
ctorfix: 324 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 737 shared return tails copied onto their paths in 250 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 117 new arrays given a slot of their own
ctorfix: 324 constructors put back in 300 classes
app classes: 2208 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 6 files from the APK added to app.jar
coverage: 99.6% (28522 of 28625 framework uses), 19 missing classes, 43 missing members
type limit: already in MobiVM's compiler
sootcheck: 2645 classes, 13597 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (19)
- android.print.PrintAttributes$Builder (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.drm.DrmManagerClient (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.media.MediaDrm (3)
- android.app.ApplicationExitInfo (2)
- android.print.PrintDocumentAdapter (2)
- android.view.textclassifier.TextClassifier (2)
- android.app.AppComponentFactory (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.print.PageRange (1)
- android.print.PrintAttributes$Margins (1)
- android.print.PrintAttributes$MediaSize (1)
- android.print.PrintAttributes$Resolution (1)
- android.print.PrintDocumentAdapter$LayoutResultCallback (1)
- android.print.PrintDocumentAdapter$WriteResultCallback (1)
- android.text.method.ArrowKeyMovementMethod (1)
- android.view.textclassifier.TextClassificationManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
verify: 0 of 13597 app methods have code the JVM cannot map
autostub: 24 classes generated (46 overrides inherited from the runtime), 40 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Notally' -> nothing changed
- tap 'Open navigation drawer' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 49 views measured
- one-view relayout: 0.11 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 30.1 ms, worst 30.1 ms over 2 taps
- frame rate after taps: 59.7 fps (1 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.omgodse.notally density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d135a518-a9f9-496b-a5bb-b492de31c5e5, tags={ com.omgodse.notally.AutoBackupWorker } ]
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget com_omgodse_notally_widget_WidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 36 ms
droid: widget com_omgodse_notally_widget_WidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget com_omgodse_notally_widget_WidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
