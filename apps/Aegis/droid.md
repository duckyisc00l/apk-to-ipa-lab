# Android-lite: Aegis

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 4405 classes
ctorfix: 852 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 857 constructors put back in 790 classes
app classes: 4562 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 6
compat: 8 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 124 files from the APK added to app.jar
coverage: 98.0% (44374 of 45278 framework uses), 64 missing classes, 241 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (51)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (42)
- android.hardware.camera2.CaptureRequest (36)
- android.app.SearchableInfo (31)
- android.graphics.SurfaceTexture (29)
- android.hardware.camera2.CameraCaptureSession$StateCallback (28)
- android.hardware.camera2.CameraDevice (23)
- android.media.Image (15)
- android.hardware.camera2.CameraDevice$StateCallback (14)
- android.hardware.camera2.params.OutputConfiguration (14)
- android.hardware.camera2.params.StreamConfigurationMap (13)
- android.hardware.camera2.CaptureRequest$Builder (12)
- android.media.Image$Plane (12)
- android.media.ImageReader (12)
- android.hardware.camera2.CameraCaptureSession (11)
- android.hardware.camera2.CameraManager (11)
- android.hardware.camera2.CaptureResult (11)
- android.provider.DocumentsContract (11)
- android.widget.NumberPicker (11)
- android.hardware.camera2.params.SessionConfiguration (9)
- android.media.MediaExtractor (9)
- android.view.inputmethod.InputConnectionWrapper (9)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 95 classes generated (120 overrides inherited from the runtime), 214 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 20 views measured
- one-view relayout: 0.44 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.beemdevelopment.aegis density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.beemdevelopment.aegis
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
