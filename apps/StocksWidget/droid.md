# Android-lite: StocksWidget

android.jar: /tmp/android-34.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 13296 classes
ctorfix: 235 interface-method calls fixed in 160 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 3 classes
ctorfix: 2355 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1425 shared return tails copied onto their paths in 786 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 385 with too small a max stack, 311 new arrays given a slot of their own
ctorfix: 2358 constructors put back in 2337 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 13492 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 32 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 124 files from the APK added to app.jar
coverage: 99.0% (19194 of 19386 framework uses), 36 missing classes, 70 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 14136 classes, 56198 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.RuntimeShader (5)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm (3)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
verify: 0 of 56198 app methods have code the JVM cannot map
lx: translated and assembled on Linux (468K for both iPhone and Simulator)
autostub: 52 classes generated (62 overrides inherited from the runtime), 75 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.graphics.RenderNode.setRenderEffect()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Exploring (taps on the app's screens)
- tap 'Last fetch: 11:18' -> opened a dialog
- tap 'Next fetch: 11:33' -> nothing changed
- tap 'Today Stocks' -> nothing changed
- tap 'Watchlist' -> the screen changed
- tap 'Trending' -> the screen changed
- tap 'Widgets' -> nothing changed
- tap 'News' -> nothing changed
- tap 'KO' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.07 ms, 7 views measured

## Speed on the bench (taps)
- tap response: median 5.7 ms, worst 14.1 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.premnirmal.tickerwidget density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/StocksProvider$fetch: Starting fetch allowScheduling=true tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=regular delayMs=900001 at=2026-12-29T11:33:05.136Z
D/WM-SystemJobScheduler: Scheduling work ID 79cb544a-085d-4665-b27b-cc5abdbc3f12Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID c0004779-3d2a-4333-9bbb-c277ba0afb8cJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1583a52e-7c76-4881-9763-3a07b5e317afJob ID 2

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.RenderNode.setRenderEffect() (2)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
- android.graphics.RuntimeShader.setFloatUniform() (1)
- android.graphics.RuntimeShader.<init> (1)
