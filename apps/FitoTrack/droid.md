# Android-lite: FitoTrack

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 160 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.8M
dex2jar: 1 dex files -> 8047 classes
ctorfix: 81 interface-method calls fixed in 46 classes
ctorfix: 1456 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4237 shared return tails copied onto their paths in 1147 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 459 with too small a max stack, 396 new arrays given a slot of their own
ctorfix: 1459 constructors put back in 1396 classes
app classes: 8251 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 31 missing methods rewritten, 17 without helper, 32 classes absent from the rt
java resources: 165 files from the APK added to app.jar
coverage: 98.6% (30299 of 30722 framework uses), 63 missing classes, 88 missing members
type limit: already in MobiVM's compiler
sootcheck: 8895 classes, 48209 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGatt (64)
- android.bluetooth.BluetoothGattCharacteristic (31)
- android.bluetooth.BluetoothDevice (29)
- android.bluetooth.BluetoothGattDescriptor (16)
- android.view.textclassifier.TextClassification (13)
- android.renderscript.Allocation (10)
- android.widget.Magnifier (10)
- android.app.RemoteAction (8)
- android.widget.Magnifier$Builder (7)
- android.media.MediaDrm (6)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.bluetooth.BluetoothGattService (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.renderscript.Type$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.bluetooth.le.BluetoothLeScanner (3)
- android.bluetooth.le.ScanSettings$Builder (3)
verify: 0 of 48209 app methods have code the JVM cannot map
lx: translated and assembled on Linux (456K for both iPhone and Simulator)
autostub: 80 classes generated (82 overrides inherited from the runtime), 89 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.xml.stream.XMLStreamConstants, javax.xml.stream.util.XMLEventConsumer, javax.xml.stream.XMLEventWriter, java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ImageView.setImageIcon

## Exploring (taps on the app's screens)
- tap 'Could not launch' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{452c8a40} is not attached to a window

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 17 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 15.2 ms, worst 15.2 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tadris.fitness density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/Instance: no Context Provided
I/Instance: Checking for unfinished workout. Result=false
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
droid-missing: ImageView.setImageIcon
D/ProfileInstaller: Installing profile for de.tadris.fitness
droid-crash: layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{452c8a40} is not attached to a window
	at androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveParentCompositionContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveComposeViewContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:750)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at androidx.appcompat.widget.ContentFrameLayout.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:750)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:309)

## Not covered yet: Android parts the app called while running (calls)
- ImageView.setImageIcon (2)

## Errors the runtime caught (the app kept going)
- layout: java.lang.IllegalStateException: Cannot locate windowRecomposer; View androidx.compose.ui.platform.ComposeView{452c8a40} is not attached to a window (3)
