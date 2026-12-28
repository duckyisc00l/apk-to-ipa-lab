# Android-lite: fExHale

android.jar: /tmp/android-34.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 688K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1520 classes
ctorfix: 271 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 681 shared return tails copied onto their paths in 316 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 71 new arrays given a slot of their own
ctorfix: 271 constructors put back in 249 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1578 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 42
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 81 files from the APK added to app.jar
coverage: 99.4% (14971 of 15062 framework uses), 18 missing classes, 47 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.database.AbstractWindowedCursor (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.ApplicationExitInfo (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 12042 app methods have code the JVM cannot map
autostub: 20 classes generated (29 overrides inherited from the runtime), 49 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1 in k 1170x2289, 64 or more colours on screen

## Missing Android features hit
- system service textservices
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.retiolus.exhale density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service textservices
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget net_retiolus_exhale_CounterWidget-small drawn 510x510 px, 0 place(s) to tap, in 214 ms
droid: widget net_retiolus_exhale_CounterWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 31 ms
droid: widget net_retiolus_exhale_CounterWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 52 ms
D/ProfileInstaller: Installing profile for net.retiolus.exhale
droid: SurfaceView surface held 1988 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.view.View.requestUnbufferedDispatch()
```

## Not covered yet: Android parts the app called while running (calls)
- system service textservices (2)
- android.view.View.requestUnbufferedDispatch() (2)
