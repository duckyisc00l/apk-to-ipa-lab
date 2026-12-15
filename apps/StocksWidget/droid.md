# Android-lite: StocksWidget

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.8M
dex2jar: 1 dex files -> 13296 classes
ctorfix: 235 interface-method calls fixed in 160 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 3 classes
ctorfix: 2355 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 385 with too small a max stack
ctorfix: 2358 constructors put back in 2337 classes
app classes: 13492 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 32 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 124 files from the APK added to app.jar
coverage: 98.5% (19106 of 19394 framework uses), 46 missing classes, 115 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.widget.Magnifier$Builder (7)
- android.graphics.RuntimeShader (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm (3)
- android.text.Annotation (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
verify: 0 of 56198 app methods have code the JVM cannot map
autostub: 68 classes generated (82 overrides inherited from the runtime), 120 members added, 0 filled in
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

## Missing Android features hit
- android.graphics.RenderNode.setRenderEffect()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Exploring (taps on the app's screens)
- tap 'Last fetch: 15:50' -> the screen changed
- tap 'Next fetch: 16:05' -> opened a dialog
- tap 'MSFT' -> opened a menu or pop-up
- tap 'Microsoft Corporation' -> nothing changed
- tap '$428.25' -> nothing changed
- tap '+0.06' -> nothing changed
- tap '+0.01%' -> nothing changed
- tap '14:43' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.09 ms, 7 views measured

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
D/StocksProvider: Scheduled next refresh reason=regular delayMs=900001 at=2026-12-15T16:05:43.262Z
D/WM-SystemJobScheduler: Scheduling work ID 50f768c3-1178-4545-b4f6-0c518930d2c1Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID f3793d2d-804a-42fe-b9f4-b899db1f3257Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1add0804-267b-41ad-9cc3-d9bbbd4c776bJob ID 2
D/WM-GreedyScheduler: Starting work for 1add0804-267b-41ad-9cc3-d9bbbd4c776b
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=1add0804-267b-41ad-9cc3-d9bbbd4c776b, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
E/c: [StocksApi] Yahoo quote fetch failed with code 401
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
E/c: [StocksApi] Yahoo quote fetch failed with code 401

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.RenderNode.setRenderEffect() (2)
- android.graphics.RuntimeShader.setFloatUniform() (1)
- android.graphics.RuntimeShader.<init> (1)
