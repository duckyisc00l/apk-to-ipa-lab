# Android-lite: Notally

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 2129 classes
ctorfix: 324 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 324 constructors put back in 300 classes
app classes: 2208 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 1 without helper, 2 classes absent from the rt
java resources: 6 files from the APK added to app.jar
coverage: 98.5% (28184 of 28625 framework uses), 39 missing classes, 187 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.graphics.BitmapRegionDecoder (19)
- android.media.MediaRecorder (14)
- android.media.MediaExtractor (9)
- android.system.Os (6)
- android.view.KeyCharacterMap (6)
- android.print.PrintAttributes$Builder (5)
- android.provider.DocumentsContract (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.app.AppOpsManager (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.system.OsConstants (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.drm.DrmManagerClient (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.media.MediaDrm (3)
- android.provider.ContactsContract$Contacts (3)
- android.widget.Chronometer (3)
- android.app.ApplicationExitInfo (2)
- android.app.DatePickerDialog (2)
- android.app.TimePickerDialog (2)
autostub: 60 classes generated (74 overrides inherited from the runtime), 172 members added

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
- android.widget.CompoundButton.getButtonTintList()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 49 views measured
- one-view relayout: 0.10 ms, 11 views measured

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
droid-missing: android.widget.CompoundButton.getButtonTintList()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8e7492b2-1b6c-4f0f-8ecb-e9bd9316fd40, tags={ com.omgodse.notally.AutoBackupWorker } ]
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.CompoundButton.getButtonTintList() (2)
