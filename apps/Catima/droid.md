# Android-lite: Catima

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: 2 dex files -> 4277 classes
ctorfix: 850 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 854 constructors put back in 796 classes
app classes: 4406 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.5% (48866 of 49106 framework uses), 41 missing classes, 103 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.controls.Control$StatefulBuilder (10)
- android.service.controls.Control$StatelessBuilder (7)
- android.bluetooth.BluetoothSocket (6)
- android.graphics.pdf.PdfRenderer (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.bluetooth.BluetoothDevice (4)
- android.graphics.pdf.PdfRenderer$Page (4)
- android.text.PrecomputedText$Params (4)
- android.app.PictureInPictureUiState (3)
- android.bluetooth.BluetoothServerSocket (3)
- android.os.DropBoxManager$Entry (3)
- android.text.style.TtsSpan$Builder (3)
- android.view.ContentInfo (3)
- android.view.ScrollCaptureSession (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.drm.DrmManagerClient (2)
- android.graphics.YuvImage (2)
verify: 0 of 26810 app methods have code the JVM cannot map
autostub: 61 classes generated (80 overrides inherited from the runtime), 100 members added, 0 filled in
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
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Catima' -> nothing changed
- tap 'Click the + plus button to add' -> nothing changed
- tap 'from the ⋮ menu' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 18 views measured
- one-view relayout: 0.27 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.hackerchick.catima density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for me.hackerchick.catima, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for me.hackerchick.catima
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
