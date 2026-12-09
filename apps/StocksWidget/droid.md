# Android-lite: StocksWidget

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 1 dex files -> 13296 classes
ctorfix: 235 interface-method calls fixed in 160 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 3 classes
ctorfix: 2355 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 385 with too small a max stack
ctorfix: 2358 constructors put back in 2337 classes
app classes: 13493 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 20 missing methods rewritten, 9 without helper, 24 classes absent from the rt
java resources: 124 files from the APK added to app.jar
coverage: 97.0% (18821 of 19394 framework uses), 59 missing classes, 259 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ActivityOptions (16)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.app.SearchableInfo (6)
- android.app.AppOpsManager (5)
- android.graphics.RuntimeShader (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.InputContentInfo (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm (3)
- android.text.Annotation (3)
autostub: 86 classes generated (91 overrides inherited from the runtime), 261 members added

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
- android.graphics.RenderNode.setRenderEffect()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.11 ms, 7 views measured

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
D/AlarmScheduler: Scheduled for 870 minutes
D/StocksProvider: Scheduled next refresh reason=regular delayMs=52200000 at=2026-12-10T09:30:10.564Z
D/WM-SystemJobScheduler: Scheduling work ID b7ffb85a-7735-4f0e-9c89-256a7ac59308Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 3bbec0e1-6ade-4d10-9448-e3dc57a0918bJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebfJob ID 2
D/WM-GreedyScheduler: Starting work for 2adac2d2-4111-4eca-a37f-135b0f9a2ebf
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
E/c: [StocksApi] Yahoo quote fetch failed with code 401
E/c: [StocksApi] Yahoo quote fetch failed with code 401
droid-missing: android.graphics.RenderNode.setRenderEffect()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0)
D/WM-WorkerWrapper: Starting work for com.github.premnirmal.ticker.portfolio.CleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0) is already enqueued for processing
D/CleanupWorker: Cleanup success
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, tags={ com.github.premnirmal.ticker.portfolio.CleanupWorker,CleanupWorker_Periodic } ]
D/WM-Processor: s 2adac2d2-4111-4eca-a37f-135b0f9a2ebf executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebf
D/WM-SystemJobService: 2adac2d2-4111-4eca-a37f-135b0f9a2ebf executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebfJob ID 2
D/WM-StopWorkRunnable: StopWorkRunnable for 2adac2d2-4111-4eca-a37f-135b0f9a2ebf; Processor.stopWork = false
D/StocksProvider$fetch: Fetch succeeded stocks=5

## Not covered yet: Android parts the app called while running (calls)
- android.graphics.RenderNode.setRenderEffect() (2)
- android.graphics.RuntimeShader.setFloatUniform() (1)
- android.graphics.RuntimeShader.<init> (1)
