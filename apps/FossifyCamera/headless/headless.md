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
Camera                                       State                 
-------------------------------------------------------------------
Camera@40e69dd0[id=1]                        UNKNOWN               
Camera@6eeefa74[id=0]                        CLOSING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=CLOSING, error=null} from CLOSING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSING, error=null}
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Resetting Capture Session
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-cced888b-dd81-4ee2-8cec-88997d2143f9
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Skipping Capture Session state check due to current camera state: CLOSING and previous session status: false
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Releasing session in state CLOSING
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} closing camera
D/SupportedOutputSizesCollector: useCaseConfig = K.j0@20312893, candidateSizes = [4032x3024, 1920x1080, 1440x1080, 1280x720, 640x480]
D/SyncCaptureSessionBase: [x.D0@7d9766c3] getSurface done with results: [null, null]
D/DynamicRangeResolver: Resolved dynamic range for use case E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed2 to no compatible HDR dynamic ranges.
DynamicRange@75b25825{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@20f12539{encoding=SDR, bitDepth=8}
D/SupportedSurfaceCombination: resolvedDynamicRanges = {K.j0@20312893=DynamicRange@20f12539{encoding=SDR, bitDepth=8}, K.B0@2a7b6f69=DynamicRange@20f12539{encoding=SDR, bitDepth=8}}
D/SupportedSurfaceCombination: getSuggestedStreamSpecifications: isPreviewStabilizationOn = false, mIsPreviewStabilizationSupported = false, isFeatureComboInvocation = false
D/SupportedSurfaceCombination: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} CameraDevice.onClosed()
D/SupportedSurfaceCombination: resolveSpecsBySettings: featureSettings = FeatureSettings{getCameraMode=0, hasVideoCapture=false, getRequiredMaxBitDepth=8, isPreviewStabilizationOn=false, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, getTargetFpsRange=[0, 0], isStrictFpsRequired=false}
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Transitioning camera internal state: CLOSING --> INITIALIZED
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/SupportedSurfaceCombination: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs{bestSizes=[4032x3024, 1440x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed2
D/Preview: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1440x1080, originalConfiguredResolution=1440x1080, dynamicRange=DynamicRange@20f12539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@70eecdc2, zslDisabled=false}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](U.m@c41709a}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](E.h0@5528a42c}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](E.h0@5528a42c}
D/DeferrableSurface: use count+1, useCount=1 E.h0@5528a42c
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-cced888b-dd81-4ee2-8cec-88997d2143f9
D/ImageCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@20f12539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@6cc0bcf6, zslDisabled=false}, secondaryStreamSpec null
D/ImageCapture: createPipeline(cameraId: 0, streamSpec: StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@20f12539{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@6cc0bcf6, zslDisabled=false})
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](E.h0@29539e36}
D/ImageCapture: onCameraControlReady
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/ImageCapture: setFlashMode: flashMode = 1
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@40e69dd0[id=1]                        UNKNOWN               
Camera@6eeefa74[id=0]                        CLOSED                
-------------------------------------------------------------------
Open count: 0 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=CLOSED, error=null} from CLOSED and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSED, error=null}
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Unable to configure camera cancelled
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use cases [E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209, E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@6eeefa74[id=0]) [Available Cameras: 1, Already Open: false (Previous state: CLOSED)] --> SUCCESS
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@40e69dd0[id=1]                        UNKNOWN               
Camera@6eeefa74[id=0]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Opening camera.
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Transitioning camera internal state: INITIALIZED --> OPENING
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
av: camera 0 opened (test pattern)
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/PreviewView: Surface requested by Preview.
D/SurfaceViewImpl: Surface destroyed.
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
camera2: camera 0 (test pattern) opened
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@c41709a
D/DeferrableSurface: Surface terminated[total_surfaces=2, used_surfaces=1](U.m@c41709a}
D/DeferrableSurface: use count-1,  useCount=0 closed=false E.h0@5528a42c
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} CameraDevice.onOpened()
D/DeferrableSurface: Surface no longer in use[total_surfaces=2, used_surfaces=0](E.h0@5528a42c}
D/DeferrableSurface: surface closed,  useCount=0 closed=true E.h0@5528a42c
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](E.h0@5528a42c}
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Transitioning camera internal state: OPENING --> OPENED
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@433ffad1}
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@40e69dd0[id=1]                        UNKNOWN               
Camera@6eeefa74[id=0]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209 RESET
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Releasing session in state OPENED
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Unable to configure camera cancelled
D/SyncCaptureSessionBase: [x.D0@1f3a8dd9] getSurface done with results: [null, Surface(ImageReader)]
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Posting surface closed
java.lang.Throwable
	at x.u.u(Unknown Source)
	at O.j.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at E.n.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@433ffad1
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](U.m@433ffad1}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@2d35442b}
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](E.h0@30c0ccff}
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](E.h0@30c0ccff}
D/DeferrableSurface: use count+1, useCount=1 E.h0@30c0ccff
D/PreviewView: Surface requested by Preview.
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Use case E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209 RESET
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Releasing session in state OPENED
D/SurfaceViewImpl: Wait for new Surface creation.
D/UseCaseAttachState: Active and attached use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/UseCaseAttachState: All use case: [E.K-cced888b-dd81-4ee2-8cec-88997d2143f951460663, E.X-b6001af4-c063-4f0d-bc20-9af1b1f96ed21198817209] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
droid: SurfaceView 1440x1080 attached, 1 callbacks: surface created
droid: SurfaceView 1440x1080 attached, 1 callbacks: surface created
D/SurfaceViewImpl: Surface created.
D/SurfaceViewImpl: Surface changed. Size: 1440x1080
D/SurfaceViewImpl: Surface set on Preview.
D/SyncCaptureSessionBase: [x.D0@17f10f53] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/SyncCaptureSessionImpl: [x.D0@17f10f53] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 E.h0@30c0ccff
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](E.h0@29539e36}
D/DeferrableSurface: use count+1, useCount=1 E.h0@29539e36
camera2: session with preview, reader 4032x3024 format 0x100
D/SyncCaptureSessionImpl: [x.D0@17f10f53] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
camera2: camera 0 streaming 1440x1080 to 1 preview(s)
av: surface 2 shows 1440x1080
D/CaptureSession: Issuing capture request.
D/CaptureSession: Skipping capture request with invalid surface: E.h0@5528a42c
D/CaptureSession: Skipping issuing burst request due to no valid request elements
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 2 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
av: surface 2 showed 30 frames
D/ImageCapture: takePictureInternal
D/TakePictureManagerImpl: Issue the next TakePictureRequest.
D/Camera2CapturePipeline: createPipeline: captureMode = 1, flashMode = 1, flashType = 0, pipeline tasks = [x.H@5ce1aae9]
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: Trigger AE
D/FocusMeteringControl: triggerAePrecapture
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
D/FocusMeteringControl: triggerAePrecapture: triggering capture request completed
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
D/ConvergenceUtils: checkCaptureResult, AE=CONVERGED AF =PASSIVE_FOCUSED AWB=CONVERGED
D/Camera2CapturePipeline: applyStillCaptureTemplate: templateToModify = -1
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
av: camera 0 photo 4032x3024, 211271 bytes
perf: camera2 photo 4032x3024 in 418 ms
D/Camera2CapturePipeline: cancel TriggerAePreCapture
D/Camera2CameraImpl: {Camera@6eeefa74[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
D/TakePictureManagerImpl: Issue the next TakePictureRequest.
D/TakePictureManagerImpl: No new request.
SoundPool: no such sound file /product/media/audio/ui/camera_click.ogg
E/MediaActionSound: OnLoadCompleteListener() error: 1 loading sound: b6.j@13f95696
droid-missing: android.graphics.BitmapRegionDecoder.newInstance()
droid-crash: uncaught on Thread-5: java.lang.NullPointerException: newInstance(...) must not be null
	at E.d.u(Unknown Source)
	at A6.c.a(Unknown Source)
	at w6.e.a(Unknown Source)
	at V0.l.a(Unknown Source)
	at G1.v.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

```
