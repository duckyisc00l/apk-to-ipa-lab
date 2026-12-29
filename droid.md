# Android-lite: xHail

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3883 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 639 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1901 shared return tails copied onto their paths in 502 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 216 new arrays given a slot of their own
ctorfix: 643 constructors put back in 614 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3986 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 11 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 121 files from the APK added to app.jar
coverage: 99.5% (38420 of 38616 framework uses), 37 missing classes, 71 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.app.RemoteAction (7)
- android.view.textclassifier.TextClassification (7)
- android.service.notification.NotificationListenerService (4)
- android.service.quicksettings.Tile (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.drm.DrmManagerClient (3)
- android.media.MediaDrm (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.RegionIterator (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.os.FileUtils (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 23021 app methods have code the JVM cannot map
autostub: 53 classes generated (60 overrides inherited from the runtime), 69 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 1 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Hail' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Tap to multiselect' -> opened a menu or pop-up
- tap 'Collapse' -> the screen changed
- tap 'Selected: 0' -> nothing changed
- tap 'Nothing here' -> nothing changed
- tap 'Home' -> nothing changed
- tap 'Apps' -> the screen changed; error: droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 73 views measured
- one-view relayout: 0.22 ms, 25 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 12.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.aistra.hail density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for com.aistra.hail
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{107ed6fc id 7f0901e1}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{107ed6fc id 7f0901e1}
droid-toast: Tap to multiselect
droid-crash: uncaught on main: java.lang.NoSuchFieldException: privateFlags

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on main: java.lang.NoSuchFieldException: privateFlags (4)
