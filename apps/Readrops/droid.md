# Android-lite: Readrops

android.jar: /tmp/android-34.jar
assets: 6 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: 2 dex files -> 7305 classes
ctorfix: 1294 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 4354 shared return tails copied onto their paths in 1655 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 370 new arrays given a slot of their own
ctorfix: 1294 constructors put back in 1252 classes
app classes: 7480 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 127 files from the APK added to app.jar
coverage: 99.5% (30693 of 30835 framework uses), 33 missing classes, 68 missing members
type limit: already in MobiVM's compiler
sootcheck: 7917 classes, 38042 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.nfc.FormatException (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.accessibilityservice.AccessibilityServiceInfo (1)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaScannerConnection (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.SegmentFinder (1)
- android.text.style.TtsSpan$Builder (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 38042 app methods have code the JVM cannot map
lx: translated and assembled on Linux (468K for both iPhone and Simulator)
autostub: 52 classes generated (74 overrides inherited from the runtime), 72 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 3 (java.util.StringJoiner, java.nio.file.FileSystems, java.nio.file.FileSystemException)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Readrops' -> nothing changed
- tap 'Local' -> nothing changed
- tap 'External' -> nothing changed
- tap 'FreshRSS' -> the screen changed
- tap 'Please provide the service roo' -> nothing changed; keyboard came up, typed text showed
- tap 'Password' -> nothing changed; keyboard came up, typed text showed
- tap 'This is your FreshRSS API pass' -> nothing changed; keyboard came up, typed text showed
- tap '••' -> nothing changed; keyboard came up, typed text showed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 3.7 ms, worst 17.0 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.readrops.app density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for com.readrops.app
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8011, action 5)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8011, action 5)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8081, action 6)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
