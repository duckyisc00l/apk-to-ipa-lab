# Android-lite: GrapheneCamera

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 964K
dex2jar: 1 dex files -> 2702 classes
ctorfix: 23 interface-method calls fixed in 17 classes
ctorfix: 509 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 705 shared return tails copied onto their paths in 310 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 122 with too small a max stack, 269 new arrays given a slot of their own
ctorfix: 512 constructors put back in 473 classes
app classes: 2774 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 18 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 73 files from the APK added to app.jar
coverage: 99.5% (32280 of 32444 framework uses), 23 missing classes, 47 missing members
type limit: already in MobiVM's compiler
sootcheck: 3211 classes, 15887 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (20)
- android.media.ImageWriter (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.EncoderProfiles (9)
- android.hardware.camera2.CameraExtensionCharacteristics (8)
- android.media.MediaMuxer (8)
- android.hardware.camera2.CameraExtensionSession (4)
- android.view.RoundedCorner (4)
- android.graphics.BitmapRegionDecoder (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.media.AudioRecordingConfiguration (3)
- android.view.PixelCopy (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.camera2.params.ExtensionSessionConfiguration (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession (1)
- android.hardware.camera2.params.MultiResolutionStreamInfo (1)
verify: 0 of 15887 app methods have code the JVM cannot map
lx: translated and assembled on Linux (476K for both iPhone and Simulator)
autostub: 32 classes generated (47 overrides inherited from the runtime), 47 members added, 0 filled in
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
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.CamcorderProfile.getAll()
- android.hardware.camera2.CameraManager.getCameraExtensionCharacteristics()
- android.system.Os.write()
- android.view.PixelCopy.request()
- android.view.View.setRenderEffect()

## Exploring (taps on the app's screens)
- tap 'Capture' -> the screen changed
- tap 'Open gallery' -> opened InAppGallery
- tap 'VIDEO' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 54 views measured
- one-view relayout: 0.21 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 3.0 ms, worst 33.0 ms over 3 taps
- frame rate after taps: 58.4 fps (7 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce
D/CXCP: DynamicRangeResolver: Resolved dynamic range for use case nv0-3e78aa4e-3480-451a-817c-dda95a9e98ce to no compatible HDR dynamic ranges.
DynamicRange@3fc9504b{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}
D/CXCP: resolvedDynamicRanges = {qh1@4a3e3e8b=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, zg0@71104a4=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, ov0@4985cbcb=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}}
D/CXCP: getSuggestedStreamSpecifications: isPreviewStabilizationSupported = false, isFeatureComboInvocation = false
D/CXCP: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/CXCP: resolveSpecsBySettings: featureSettings = FeatureSettings(cameraMode=0, requiredMaxBitDepth=8, hasVideoCapture=true, videoStabilization=OFF, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, targetFpsRange=[0, 0], isStrictFpsRequired=false)
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CameraQuirks: camera2 CameraQuirks = CloseCaptureSessionOnVideoQuirk | FinalizeSessionOnCloseQuirk
D/CXCP: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs(bestSizes=[1920x1080, 1920x1080, 1920x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647)
W/CXCP: Detaching [] from UseCaseManager<CameraGraphConfigProvider<CameraId-0>> (Ignored)
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = VideoCapture:oh1-118df15f-adbe-41b4-bb7d-3e835c4169f4
D/VideoCapture: Update custom order resolutions: requestedDynamicRange = DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType = 0, targetFrameRate = [0, 0]
D/VideoCapture: supportedQualities = []
W/VideoCapture: Can't find any supported quality on the device.
D/VideoCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1920x1080, originalConfiguredResolution=1920x1080, dynamicRange=DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=ti@332a7fce, zslDisabled=true}, secondaryStreamSpec null
D/MediaConfigUtil: Resolving MediaInfo for MediaSpec: MediaSpec{videoSpec=VideoSpec{qualitySelector=QualitySelector{preferredQualities=[ConstantQuality{value=1, highSpeedValue=2001, name=HIGHEST, typicalSizes=[]}], fallbackStrategy=RuleStrategy{fallbackQuality=ConstantQuality{value=-1, highSpeedValue=-1, name=NONE, typicalSizes=[]}, fallbackRule=0}}, encodeFrameRate=0, bitrate=0, aspectRatio=-1, mimeType=<Unspecified>}, audioSpec=AudioSpec{bitrate=0, sourceFormat=-1, source=-1, sampleRate=0, channelCount=-1, mimeType=<Unspecified>}, outputFormat=-1}, DynamicRange: DynamicRange@2e6a5539{encoding=SDR, bitDepth=8}, EncoderProfiles: null

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.setRenderEffect() (1)
- android.view.PixelCopy.request() (1)
- android.system.Os.write() (1)
- android.media.CamcorderProfile.getAll() (1)
- android.hardware.camera2.CameraManager.getCameraExtensionCharacteristics() (1)
