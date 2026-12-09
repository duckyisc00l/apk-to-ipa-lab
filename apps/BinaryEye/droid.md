# Android-lite: BinaryEye

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 3041 classes
ctorfix: 671 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 671 constructors put back in 640 classes
app classes: 3147 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 5 missing methods rewritten, 0 without helper, 13 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 96.7% (25930 of 26825 framework uses), 68 missing classes, 195 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (59)
- android.net.wifi.WifiConfiguration (45)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (42)
- android.hardware.camera2.CaptureRequest (42)
- android.app.SearchableInfo (31)
- android.graphics.SurfaceTexture (29)
- android.hardware.camera2.CameraCaptureSession$StateCallback (26)
- android.hardware.camera2.CameraDevice (24)
- android.hardware.camera2.CaptureResult (17)
- android.net.wifi.WifiEnterpriseConfig (17)
- android.hardware.camera2.params.StreamConfigurationMap (15)
- android.media.Image (15)
- android.hardware.camera2.CameraDevice$StateCallback (14)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.hardware.camera2.CameraManager (13)
- android.hardware.camera2.CaptureRequest$Builder (12)
- android.media.Image$Plane (12)
- android.media.ImageReader (12)
- android.hardware.camera2.CameraCaptureSession (11)
- android.hardware.camera2.params.SessionConfiguration (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.media.CamcorderProfile (8)
autostub: 110 classes generated (106 overrides inherited from the runtime), 175 members added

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
- system service display

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.17 ms, 25 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.binaryeye density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service display
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
```

## Not covered yet: Android parts the app called while running (calls)
- system service display (2)
