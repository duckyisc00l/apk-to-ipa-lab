SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 12000` -> ok
- `shot 0-start` -> saved 0-start.png
- `wait 2000` -> ok
- `wait 2000` -> ok
- `shot 1-after-scroll` -> saved 1-after-scroll.png
- `tapxy 50% 50%` -> ok
- `wait 4000` -> ok
- `shot 2-after-tap` -> saved 2-after-tap.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.View.setRenderEffect()
- android.icu.util.LocaleData.getMeasurementSystem()
- android.widget.TextView.getJustificationMode()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.12 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.rogeriodocarmo.miroji density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Schedule
W/unknown:BridgelessReact: ReactHost{0}.attachSurface(surfaceId = 0)
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Start
W/unknown:BridgelessReact: ReactHost{0}.getJSBundleLoader()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactContext(): Creating BridgelessReactContext
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Creating ReactInstance
W/unknown:BridgelessReact: ReactHost{0}.onHostResume(activity)
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Loading JS Bundle
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)
W/unknown:BridgelessReact: ReactHost{0}.startSurface(surfaceId = 0): Execute
W/unknown:BridgelessReact: ReactContext.onHostResume()
W/unknown:BridgelessReact: ReactHost{0}.getOrCreateReactInstanceTask(): Executing ReactInstanceEventListeners
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.V
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class expo.modules.kotlin.views.GroupViewManagerWrapper
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.p
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.reactnativecommunity.slider.ReactSliderManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.c
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.j
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.view.ReactViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.d
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactVirtualTextViewManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.s
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.e
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.F
W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager
W/b: [WARNING] Bridgeless doesn't support CatalystInstance. Accessing an API that's not part of the new architecture is not encouraged usage.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
droid-missing: android.view.View.setRenderEffect()
droid-missing: android.icu.util.LocaleData.getMeasurementSystem()
W/unknown:ReactNative: StatusBarModule: Ignored status bar change, current activity is edge-to-edge.
W/unknown:ReactNative: StatusBarModule: Ignored status bar change, current activity is edge-to-edge.
D/QuirkSettingsLoader: QuirkSettings$MetadataHolderService is not found.
D/CameraX: QuirkSettings from app metadata: null
D/CameraX: QuirkSettings by default: QuirkSettings{enabledWhenDeviceHasQuirk=true, forceEnabledQuirks=[], forceDisabledQuirks=[]}
D/DeviceQuirks: camera2 DeviceQuirks = 
D/Camera2CameraCoordinator: Updated concurrent camera map: {}
D/Camera2CameraFactory: Updated available camera list: [] -> [0, 1]
av: video writer /tmp/probe.mp4 30 fps, turned 0
D/CameraRepository: Added camera: 0
D/CameraQuirks: camera2 CameraQuirks = 
I/Camera2CameraInfo: Device Level: INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED
droid-missing: android.widget.TextView.getJustificationMode()
D/CameraRepository: Added camera: 1
D/CameraQuirks: camera2 CameraQuirks = 
I/Camera2CameraInfo: Device Level: INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED
I/CameraPresencePrvdr: Starting CameraPresenceProvider monitoring.
I/CameraPresenceSrc: First observer added. Starting monitoring.
I/Camera2PresenceSrc: Starting system availability monitoring.
D/Camera2PresenceSrc: System onCameraAvailable: 0
D/Camera2PresenceSrc: System onCameraAvailable: 1
D/Camera2PresenceSrc: [FetchData] Refreshed camera list: CameraIdentifier{cameraIds=0}, CameraIdentifier{cameraIds=1}
D/Camera2PresenceSrc: [FetchData] Refreshed camera list: CameraIdentifier{cameraIds=0}, CameraIdentifier{cameraIds=1}
D/Camera2PresenceSrc: [FetchData] Refreshed camera list: CameraIdentifier{cameraIds=0}, CameraIdentifier{cameraIds=1}
D/CameraValidator: Verifying camera lens facing on iphone, lensFacingInteger: null
D/DeviceQuirks: video DeviceQuirks = MediaCodecDefaultDataSpaceQuirk
D/Recorder: mRequiredFreeStorageBytes = 50 MB
D/DeviceQuirks: core DeviceQuirks = SurfaceOrderQuirk
D/ResolvedFeatureGroup: resolveFeatureGroup: sessionConfig = w.g0@6c4f9535, lensFacing = 0
D/CameraUseCaseAdapter: addUseCases: appUseCasesToAdd = [Preview:w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c, ImageCapture:w.V-293b3953-8590-4c44-90f0-57bf9a9b9f83, ImageAnalysis:androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb], featureGroup = null
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c
D/SupportedOutputSizesCollector: useCaseConfig = D.Y0@3d4d3fe7, candidateSizes = [1920x1080, 1440x1080, 1280x720, 640x480]
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:w.V-293b3953-8590-4c44-90f0-57bf9a9b9f83
D/SupportedOutputSizesCollector: useCaseConfig = D.C0@32f61a31, candidateSizes = [4032x3024, 1920x1080, 1440x1080, 1280x720, 640x480]
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageAnalysis:androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb
D/SupportedOutputSizesCollector: useCaseConfig = D.B0@f5c79a6, candidateSizes = [1920x1080, 1440x1080, 1280x720, 640x480]
D/DynamicRangeResolver: Resolved dynamic range for use case w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c to no compatible HDR dynamic ranges.
DynamicRange@5305c37d{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@669253b7{encoding=SDR, bitDepth=8}
D/SupportedSurfaceCombination: resolvedDynamicRanges = {D.C0@32f61a31=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, D.B0@f5c79a6=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, D.Y0@3d4d3fe7=DynamicRange@669253b7{encoding=SDR, bitDepth=8}}
D/SupportedSurfaceCombination: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/SupportedSurfaceCombination: resolveSpecsBySettings: featureSettings = FeatureSettings{getCameraMode=0, hasVideoCapture=false, getRequiredMaxBitDepth=8, isPreviewStabilizationOn=false, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, getTargetFpsRange=[0, 0], isStrictFpsRequired=false}
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/SupportedSurfaceCombination: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs{bestSizes=[4032x3024, 1440x1080, 1440x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c
D/Preview: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1440x1080, originalConfiguredResolution=1440x1080, dynamicRange=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=o.a@588ab592, zslDisabled=false}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](N.L$a@2d0566ba}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](w.I0$b@3153ddfc}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](w.I0$b@3153ddfc}
D/DeferrableSurface: use count+1, useCount=1 w.I0$b@3153ddfc
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:w.V-293b3953-8590-4c44-90f0-57bf9a9b9f83
D/ImageCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=o.a@77b325b3, zslDisabled=false}, secondaryStreamSpec null
D/ImageCapture: createPipeline(cameraId: 1, streamSpec: StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=o.a@77b325b3, zslDisabled=false})
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](D.G0@57dc9128}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageAnalysis:androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615 ACTIVE
D/ImageAnalysis: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1440x1080, originalConfiguredResolution=1440x1080, dynamicRange=DynamicRange@669253b7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=o.a@199e4c2b, zslDisabled=false}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=4, used_surfaces=1](D.G0@26f3d90c}
D/ImageCapture: onCameraControlReady
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 2
D/UseCaseAttachState: Active and attached use case: [] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652 INACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 1
D/UseCaseAttachState: Active and attached use case: [] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use cases [w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518, w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518, androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652] for camera: 1
D/PreviewView: Surface requested by Preview.
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/DeviceQuirks: view DeviceQuirks = 
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@34e6a36f[id=1]) [Available Cameras: 1, Already Open: false (Previous state: null)] --> SUCCESS
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@481e3c37[id=0]                        UNKNOWN               
Camera@34e6a36f[id=1]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Opening camera.
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Transitioning camera internal state: INITIALIZED --> OPENING
D/TextureViewImpl: SurfaceTexture available. Size: 1440x1080
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/TextureViewImpl: Surface set on Preview.
D/UseCaseAttachState: All use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518, androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652] for camera: 1
av: camera 1 opened (test pattern)
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518 ACTIVE
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615 ACTIVE
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Use case androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652 INACTIVE
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/UseCaseAttachState: Active and attached use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518] for camera: 1
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 0 - 1440, 1080), getRotationDegrees=270, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=true}
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 0 - 1440, 1080), getRotationDegrees=270, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=true} 1440x1080 true
camera2: camera 1 (test pattern) opened
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} CameraDevice.onOpened()
D/Camera2CameraImpl: {Camera@34e6a36f[id=1]} Transitioning camera internal state: OPENING --> OPENED
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@481e3c37[id=0]                        UNKNOWN               
Camera@34e6a36f[id=1]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [w.V-293b3953-8590-4c44-90f0-57bf9a9b9f832103569615, w.p0-c8715e62-a6f5-46d1-8288-897fe7ea3f5c752011518, androidx.camera.core.g-dd1b67c7-ed51-4d8a-aa76-a997196fc9cb214320652] for camera: 1
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/SyncCaptureSessionBase: [p.q2@59dac211] getSurface done with results: [Surface(TextureView), Surface(ImageReader), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/SyncCaptureSessionImpl: [p.q2@59dac211] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 w.I0$b@3153ddfc
D/DeferrableSurface: New surface in use[total_surfaces=4, used_surfaces=2](D.G0@57dc9128}
D/DeferrableSurface: use count+1, useCount=1 D.G0@57dc9128
D/DeferrableSurface: New surface in use[total_surfaces=4, used_surfaces=3](D.G0@26f3d90c}
D/DeferrableSurface: use count+1, useCount=1 D.G0@26f3d90c
camera2: session with preview, reader 4032x3024 format 0x100, reader 1440x1080 format 0x23
D/SyncCaptureSessionImpl: [p.q2@59dac211] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
camera2: camera 1 streaming 1440x1080 to 1 preview(s)
av: surface 0 shows 1440x1080
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 0 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for com.rogeriodocarmo.miroji
av: surface 0 showed 300 frames
```
