# Android-lite: Catima

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4277 classes
ctorfix: 850 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 854 constructors put back in 796 classes
app classes: 4406 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 2 missing methods rewritten, 4 without helper, 44 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 98.4% (48335 of 49107 framework uses), 70 missing classes, 310 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.hardware.Camera (21)
- android.hardware.Camera$Parameters (20)
- android.media.MediaMetadataRetriever (18)
- android.opengl.EGL14 (13)
- android.service.controls.Control$StatefulBuilder (10)
- android.system.Os (10)
- android.view.TextureView (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.location.Location (8)
- android.hardware.Camera$CameraInfo (7)
- android.service.controls.Control$StatelessBuilder (7)
- android.bluetooth.BluetoothSocket (6)
- android.hardware.Camera$Size (6)
- android.system.OsConstants (6)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.graphics.pdf.PdfRenderer (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.view.SurfaceView (5)
autostub: 102 classes generated (133 overrides inherited from the runtime), 277 members added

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
- system service search

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 18 views measured
- one-view relayout: 0.14 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.hackerchick.catima density 3.0 screen 1170x2289
I/ACRA: ACRA is enabled for me.hackerchick.catima, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service search
D/ProfileInstaller: Installing profile for me.hackerchick.catima
```

## Not covered yet: Android parts the app called while running (calls)
- system service search (2)
