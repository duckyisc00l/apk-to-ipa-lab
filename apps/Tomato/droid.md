# Android-lite: Tomato

android.jar: /tmp/android-34.jar
assets: 131 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5186 classes
ctorfix: 94 interface-method calls fixed in 54 classes
ctorfix: 927 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4079 shared return tails copied onto their paths in 729 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 216 with too small a max stack, 228 new arrays given a slot of their own
ctorfix: 930 constructors put back in 924 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 5269 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 17 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 112 files from the APK added to app.jar
coverage: 98.0% (8886 of 9069 framework uses), 41 missing classes, 51 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5913 classes, 26811 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.service.quicksettings.TileService (9)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.service.quicksettings.Tile (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.MediaDrm (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.ScrollCaptureSession (2)
verify: 0 of 26811 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 48 classes generated (57 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.service.quicksettings.TileService.requestListeningState()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap '25:00' -> the screen changed
- tap 'Up next' -> nothing changed
- tap '1 of 4' -> nothing changed
- tap '05:00' -> nothing changed
- tap 'Short break' -> nothing changed
- tap 'Focus' -> nothing changed
- tap 'Default' -> nothing changed
- tap 'Timer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 9.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.nsh07.pomodoro density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/[Koin]: [init] declare Android Context
W/[Koin]: (+) override index 'org.nsh07.pomodoro.data.AppTopicRepository::_root_' -> '[Singleton: 'org.nsh07.pomodoro.data.AppTopicRepository',binds:org.nsh07.pomodoro.data.TopicRepository]'
W/[Koin]: (+) override index 'org.nsh07.pomodoro.data.TopicRepository::_root_' -> '[Singleton: 'org.nsh07.pomodoro.data.AppTopicRepository',binds:org.nsh07.pomodoro.data.TopicRepository]'
I/[Koin]: Started 35 definitions in 0.226 ms
droid-missing: android.service.quicksettings.TileService.requestListeningState()
droid: 3 widget provider(s) drawing their iPhone widgets
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget org_nsh07_pomodoro_widget_TodayWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 142 ms
droid: widget org_nsh07_pomodoro_widget_HistoryWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen() (2)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (2)
- android.service.quicksettings.TileService.requestListeningState() (2)
- android.os.PowerManager.isLowPowerStandbyEnabled() (2)
- android.os.PowerManager.isDeviceLightIdleMode() (2)
