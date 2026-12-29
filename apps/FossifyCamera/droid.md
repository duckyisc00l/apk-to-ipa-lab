# Android-lite: FossifyCamera

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.6M
dex2jar: 1 dex files -> 5734 classes
ctorfix: 45 interface-method calls fixed in 29 classes
ctorfix: 853 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1383 shared return tails copied onto their paths in 616 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 303 with too small a max stack, 289 new arrays given a slot of their own
ctorfix: 855 constructors put back in 816 classes
app classes: 5852 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 17 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 617 files from the APK added to app.jar
coverage: 99.4% (45050 of 45329 framework uses), 50 missing classes, 69 missing members
type limit: already in MobiVM's compiler
sootcheck: 6289 classes, 32378 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Gainmap (16)
- android.media.MediaMuxer (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.EncoderProfiles (8)
- android.media.ImageWriter (8)
- android.graphics.YuvImage (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.graphics.BitmapRegionDecoder (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.media.AudioRecordingConfiguration (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 32378 app methods have code the JVM cannot map
lx: translated and assembled on Linux (580K for both iPhone and Simulator)
autostub: 66 classes generated (98 overrides inherited from the runtime), 70 members added, 0 filled in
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
- android.media.CamcorderProfile.getAll()
- android.graphics.BitmapRegionDecoder.newInstance()

## Exploring (taps on the app's screens)
- tap 'Toggle the timer mode' -> the screen changed
- tap 'Video' -> the screen changed
- tap 'Toggle the flashlight mode' -> nothing changed
- tap 'Resolution' -> nothing changed
- tap 'Settings' -> opened SettingsActivity
- tap 'Photo' -> the screen changed
- tap 'View last captured media' -> nothing changed
- tap 'Shutter' -> nothing changed; error: droid-crash: uncaught on Thread-5: java.lang.NullPointerException: newInstance(...) must not be null
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: uncaught on Thread-5: java.lang.NullPointerException: newInstance(...) must not be null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 55 views measured
- one-view relayout: 0.19 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 4.5 ms, worst 56.3 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/VideoEncoderSession: closeInternal in RELEASED state, No-op
W/Recorder: Ignore the SurfaceRequest E.k0@48e64352 isServiced: true VideoEncoderSession: VideoEncoderSession@287770767 for SURFACE_REQUEST_NOT_CONFIGURED has been configured with a persistent in-progress recording.
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Releasing session in state OPENED
D/Camera2CameraControlImp: setActive: isActive = false
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
W/Camera2CameraImpl: Unable to find a repeating surface to attach to CaptureConfig
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/VideoUsageControl: resetDirectly: mVideoUsage reset!
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Closing camera.
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed2
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Transitioning camera internal state: OPENED --> CLOSING
D/SupportedOutputSizesCollector: useCaseConfig = K.B0@2a7b6f69, candidateSizes = [1920x1080, 1440x1080, 1280x720, 640x480]
D/CameraStateRegistry: Recalculating open cameras:

## Not covered yet: Android parts the app called while running (calls)
- android.media.CamcorderProfile.getAll() (1)
- android.graphics.BitmapRegionDecoder.newInstance() (1)

## Errors the runtime caught (the app kept going)
- uncaught on Thread-5: java.lang.NullPointerException: newInstance(...) must not be null (3)
