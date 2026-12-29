# Android-lite: NextcloudDeck

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 9473 classes
ctorfix: 245 interface-method calls fixed in 146 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 1406 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1808 shared return tails copied onto their paths in 851 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 299 with too small a max stack, 414 new arrays given a slot of their own
ctorfix: 1411 constructors put back in 1365 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 9662 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 12
compat: 52 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 123 files from the APK added to app.jar
coverage: 99.4% (68216 of 68597 framework uses), 60 missing classes, 100 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 10306 classes, 53056 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (17)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.MediaDrm (12)
- android.widget.Magnifier (10)
- android.view.RoundedCorner (9)
- android.media.EncoderProfiles (8)
- android.media.ImageWriter (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.hardware.camera2.CameraExtensionSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.service.quicksettings.TileService (5)
- android.text.style.TtsSpan$Builder (5)
- android.view.textclassifier.TextClassifier (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
verify: 0 of 53056 app methods have code the JVM cannot map
lx: translated and assembled on Linux (580K for both iPhone and Simulator)
autostub: 77 classes generated (88 overrides inherited from the runtime), 104 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 16 views measured
- one-view relayout: 0.45 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.nextcloud.deck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 108 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 25 ms
D/ProfileInstaller: Installing profile for it.niedermann.nextcloud.deck
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
