# Android-lite: xCatima

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4277 classes
ctorfix: 850 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1300 shared return tails copied onto their paths in 530 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 510 new arrays given a slot of their own
ctorfix: 854 constructors put back in 796 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4406 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.6% (48903 of 49084 framework uses), 32 missing classes, 77 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.controls.Control$StatefulBuilder (10)
- android.service.controls.Control$StatelessBuilder (7)
- android.bluetooth.BluetoothSocket (6)
- android.graphics.pdf.PdfRenderer (5)
- android.view.RoundedCorner (5)
- android.bluetooth.BluetoothDevice (4)
- android.graphics.pdf.PdfRenderer$Page (4)
- android.bluetooth.BluetoothServerSocket (3)
- android.os.DropBoxManager$Entry (3)
- android.text.style.TtsSpan$Builder (3)
- android.view.ScrollCaptureSession (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.drm.DrmManagerClient (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
- android.os.DropBoxManager (2)
- android.view.ScrollCaptureTarget (2)
- android.view.SoundEffectConstants (2)
verify: 0 of 26810 app methods have code the JVM cannot map
autostub: 46 classes generated (65 overrides inherited from the runtime), 74 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Catima' -> nothing changed
- tap 'Click the + plus button to add' -> nothing changed
- tap 'from the ⋮ menu' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 18 views measured
- one-view relayout: 0.14 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 59.9 ms, worst 61.8 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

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
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException: / by zero
D/ProfileInstaller: Installing profile for me.hackerchick.catima
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
