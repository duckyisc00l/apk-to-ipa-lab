# Android-lite: AdAway

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 6 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.1M
dex2jar: 1 dex files -> 6047 classes
ctorfix: 3 interface-method calls fixed in 3 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 365 with too small a max stack
ctorfix: 2 constructors put back in 2 classes
app classes: 6044 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 3
compat: 23 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 99.5% (38217 of 38421 framework uses), 23 missing classes, 77 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.transition.TransitionSet (17)
- android.view.FrameMetrics (16)
- android.net.VpnService$Builder (14)
- android.net.VpnService (6)
- android.app.ApplicationExitInfo (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.service.quicksettings.Tile (2)
- android.service.quicksettings.TileService (2)
- android.transition.Transition$EpicenterCallback (2)
- android.app.ActivityManager$ProcessErrorStateInfo (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.security.KeyChain (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.TransitionManager (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
verify: 0 of 41110 app methods have code the JVM cannot map
autostub: 34 classes generated (33 overrides inherited from the runtime), 81 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'you like:' -> nothing changed
- tap 'Root based' -> nothing changed
- tap 'Run in' -> nothing changed
- tap 'background' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.1 ms, 66 views measured
- one-view relayout: 2.78 ms, 55 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.adaway density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/Sentry: io.sentry.auto-init read: false
I/Sentry: Retrieving auto-init from AndroidManifest.xml
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1987b2a8-c759-4ae7-89e5-0648fbb50a62, tags={ org.adaway.model.update.ApkUpdateService$ApkUpdateWorker } ]
D/ProfileInstaller: Installing profile for org.adaway
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
