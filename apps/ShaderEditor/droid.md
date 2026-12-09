# Android-lite: ShaderEditor

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2421 classes
ctorfix: 434 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 439 constructors put back in 412 classes
app classes: 2494 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 2
compat: 8 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 74 files from the APK added to app.jar
coverage: 97.4% (33107 of 34006 framework uses), 68 missing classes, 217 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (78)
- android.graphics.SurfaceTexture (33)
- android.hardware.camera2.CaptureRequest (33)
- android.hardware.camera2.CaptureResult (33)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraDevice (23)
- android.media.EncoderProfiles$VideoProfile (17)
- android.hardware.camera2.CameraManager (16)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.media.CamcorderProfile (14)
- android.hardware.camera2.params.StreamConfigurationMap (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageReader (12)
- android.drm.DrmManagerClient (10)
- android.hardware.camera2.CameraCaptureSession (10)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (10)
- android.hardware.camera2.CameraDevice$StateCallback (10)
- android.media.MediaDrm (10)
- android.service.wallpaper.WallpaperService$Engine (10)
- android.hardware.camera2.params.InputConfiguration (9)
- android.view.inputmethod.InputConnectionWrapper (9)
autostub: 88 classes generated (73 overrides inherited from the runtime), 196 members added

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
- android.widget.CompoundButton.getButtonTintMode()
- android.widget.TextView.getFontFeatureSettings()
- Bitmap.getPixels
- Bitmap.setPixels
- Bitmap.compress of a drawn bitmap

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 29 views measured
- one-view relayout: 0.14 ms, 17 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in ShaderView (depth 16, stencil 0)
- GL context ES 2

## Log (last 200 lines)
```
droid: start de.markusfisch.android.shadereditor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/DividerItem: @android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()
droid-missing: android.widget.CompoundButton.getButtonTintMode()
droid-missing: android.widget.TextView.getFontFeatureSettings()
headless: GL context ES 3
headless: GL surface in ShaderView (depth 16, stencil 0)
headless: GL frame 1 (3 GL calls so far)
headless: GL context ES 2
droid-missing: Bitmap.getPixels
droid-missing: Bitmap.setPixels
droid-missing: Bitmap.compress of a drawn bitmap
headless: GL frame 60 (79 GL calls so far)
D/ProfileInstaller: Installing profile for de.markusfisch.android.shadereditor
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getFontFeatureSettings() (2)
- android.widget.CompoundButton.getButtonTintMode() (2)
- Bitmap.setPixels (2)
- Bitmap.getPixels (2)
- Bitmap.compress of a drawn bitmap (2)
