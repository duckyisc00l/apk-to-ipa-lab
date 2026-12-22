SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.CamcorderProfile.getAll()

## Exploring (taps on the app's screens)
- tap 'Toggle the timer mode' -> the screen changed
- tap 'Video' -> the screen changed
- tap 'Toggle the flashlight mode' -> nothing changed
- tap 'Resolution' -> nothing changed
- tap 'Settings' -> opened SettingsActivity
- tap 'Photo' -> the screen changed
- tap 'View last captured media' -> nothing changed
- tap 'Shutter' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 55 views measured
- one-view relayout: 0.46 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 6.9 ms, worst 74.9 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
W/RecorderVideoCapabilities: Camera EncoderProfilesProvider doesn't contain any supported Quality.
W/VideoEncoderInfoImpl: Unable to find a VideoEncoderInfoImpl
androidx.camera.video.internal.encoder.InvalidConfigException: java.io.IOException: no encoder for video/avc
	at m0.a.a(Unknown Source)
	at l0.D.a(Unknown Source)
	at C3.k.M(Unknown Source)
	at C3.k.i(Unknown Source)
	at h3.a.p(Unknown Source)
	at h3.a.n(Unknown Source)
	at g0.c.n(Unknown Source)
	at n0.a.n(Unknown Source)
	at g0.c.h(Unknown Source)
	at e0.o.<init>(Unknown Source)
	at e0.J.<init>(Unknown Source)
	at e0.I.d(Unknown Source)
	at e0.I.h(Unknown Source)
	at e0.I.v(Unknown Source)
	at e0.I.u(Unknown Source)
	at e0.I.t(Unknown Source)
	at J4.c.run(Unknown Source)
	at M3.a.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 23 more

D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use cases [E.X-9d64c888-cc30-4a55-a968-cf8f39c21380766696861, e0.T-c5c79bf8-55e4-401e-849c-545292c96629829737737] now DETACHED for camera
D/UseCaseAttachState: All use case: [] for camera: 0
D/ResolvedFeatureGroup: resolveFeatureGroup: sessionConfig = E.P@43c67247, lensFacing = 1
W/VideoEncoderInfoImpl: Unable to find a VideoEncoderInfoImpl
androidx.camera.video.internal.encoder.InvalidConfigException: java.io.IOException: no encoder for video/avc
	at m0.a.a(Unknown Source)
	at l0.D.a(Unknown Source)
	at C3.k.M(Unknown Source)
	at C3.k.i(Unknown Source)
	at h3.a.p(Unknown Source)
	at h3.a.n(Unknown Source)
	at g0.c.n(Unknown Source)
	at n0.a.n(Unknown Source)
	at g0.c.h(Unknown Source)
	at e0.o.<init>(Unknown Source)
	at e0.J.<init>(Unknown Source)
	at e0.I.d(Unknown Source)
	at e0.I.h(Unknown Source)
	at e0.I.v(Unknown Source)
	at e0.I.u(Unknown Source)
	at e0.I.t(Unknown Source)
	at J4.c.run(Unknown Source)
	at M3.a.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 23 more

D/Camera2CameraImpl: {Camera@40490f00[id=0]} Resetting Capture Session
D/CameraUseCaseAdapter: addUseCases: appUseCasesToAdd = [Preview:E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1, ImageCapture:E.K-47a3d508-3205-473d-8454-b34cd14b5b27], featureGroup = null
W/VideoEncoderInfoImpl: Unable to find a VideoEncoderInfoImpl
androidx.camera.video.internal.encoder.InvalidConfigException: java.io.IOException: no encoder for video/avc
	at m0.a.a(Unknown Source)
	at l0.D.a(Unknown Source)
	at C3.k.M(Unknown Source)
	at C3.k.i(Unknown Source)
	at h3.a.p(Unknown Source)
	at h3.a.n(Unknown Source)
	at g0.c.n(Unknown Source)
	at n0.a.n(Unknown Source)
	at g0.c.h(Unknown Source)
	at e0.o.<init>(Unknown Source)
	at e0.J.<init>(Unknown Source)
	at e0.I.d(Unknown Source)
	at e0.I.h(Unknown Source)
	at e0.I.v(Unknown Source)
	at e0.I.u(Unknown Source)
	at e0.I.t(Unknown Source)
	at J4.c.run(Unknown Source)
	at M3.a.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: no encoder for video/avc
	at android.media.MediaCodec.createEncoderByType(MediaCodec.java:89)
	... 23 more

E/CapabilitiesByQuality: No supported EncoderProfiles
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Releasing session in state OPENED
D/Recorder: Using supported quality of ConstantQuality{value=-1, highSpeedValue=-1, name=NONE, typicalSizes=[]} for surface size 1920x1080
D/Recorder: mResolvedEncoderProfiles = null
D/Camera2CameraControlImp: setActive: isActive = false
D/Recorder: Try to safely release video encoder: null
D/VideoEncoderSession: closeInternal in RELEASED state, No-op
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
W/Recorder: Ignore the SurfaceRequest E.k0@5149f008 isServiced: true VideoEncoderSession: VideoEncoderSession@1677504308 for SURFACE_REQUEST_NOT_CONFIGURED has been configured with a persistent in-progress recording.
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
W/Camera2CameraImpl: Unable to find a repeating surface to attach to CaptureConfig
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/VideoUsageControl: resetDirectly: mVideoUsage reset!
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Closing camera.
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Transitioning camera internal state: OPENED --> CLOSING
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@763e468b[id=1]                        UNKNOWN               
Camera@40490f00[id=0]                        CLOSING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=CLOSING, error=null} from CLOSING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSING, error=null}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Skipping Capture Session state check due to current camera state: CLOSING and previous session status: false
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Releasing session in state CLOSING
D/SupportedOutputSizesCollector: useCaseConfig = K.B0@726386ed, candidateSizes = [1920x1080, 1440x1080, 1280x720, 640x480]
D/Camera2CameraImpl: {Camera@40490f00[id=0]} closing camera
D/SyncCaptureSessionBase: [x.D0@774230ba] getSurface done with results: [null, null]
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-47a3d508-3205-473d-8454-b34cd14b5b27
D/Camera2CameraImpl: {Camera@40490f00[id=0]} CameraDevice.onClosed()
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Transitioning camera internal state: CLOSING --> INITIALIZED
D/SupportedOutputSizesCollector: useCaseConfig = K.j0@649f2009, candidateSizes = [4032x3024, 1920x1080, 1440x1080, 1280x720, 640x480]
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@763e468b[id=1]                        UNKNOWN               
Camera@40490f00[id=0]                        CLOSED                
-------------------------------------------------------------------
Open count: 0 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=CLOSED, error=null} from CLOSED and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSED, error=null}
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/DynamicRangeResolver: Resolved dynamic range for use case E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1 to no compatible HDR dynamic ranges.
DynamicRange@758a34ce{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}
D/SupportedSurfaceCombination: resolvedDynamicRanges = {K.j0@649f2009=DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}, K.B0@726386ed=DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}}
D/SupportedSurfaceCombination: getSuggestedStreamSpecifications: isPreviewStabilizationOn = false, mIsPreviewStabilizationSupported = false, isFeatureComboInvocation = false
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Unable to configure camera cancelled
D/SupportedSurfaceCombination: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/SupportedSurfaceCombination: resolveSpecsBySettings: featureSettings = FeatureSettings{getCameraMode=0, hasVideoCapture=false, getRequiredMaxBitDepth=8, isPreviewStabilizationOn=false, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, getTargetFpsRange=[0, 0], isStrictFpsRequired=false}
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/SupportedSurfaceCombination: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs{bestSizes=[4032x3024, 1440x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647}
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1
D/Preview: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1440x1080, originalConfiguredResolution=1440x1080, dynamicRange=DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@14bb2297, zslDisabled=false}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](U.m@69adf72c}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](E.h0@51650883}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](E.h0@51650883}
D/DeferrableSurface: use count+1, useCount=1 E.h0@51650883
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-47a3d508-3205-473d-8454-b34cd14b5b27
D/ImageCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@c1fca1e, zslDisabled=false}, secondaryStreamSpec null
D/ImageCapture: createPipeline(cameraId: 0, streamSpec: StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@2a7686a7{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@c1fca1e, zslDisabled=false})
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](E.h0@241a53ef}
D/ImageCapture: onCameraControlReady
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/ImageCapture: setFlashMode: flashMode = 1
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use cases [E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856, E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@40490f00[id=0]) [Available Cameras: 1, Already Open: false (Previous state: CLOSED)] --> SUCCESS
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@763e468b[id=1]                        UNKNOWN               
Camera@40490f00[id=0]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Opening camera.
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Transitioning camera internal state: INITIALIZED --> OPENING
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
av: camera 0 opened (test pattern)
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/PreviewView: Surface requested by Preview.
D/SurfaceViewImpl: Surface destroyed.
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
camera2: camera 0 (test pattern) opened
D/Camera2CameraImpl: {Camera@40490f00[id=0]} CameraDevice.onOpened()
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Transitioning camera internal state: OPENING --> OPENED
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@763e468b[id=1]                        UNKNOWN               
Camera@40490f00[id=0]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@69adf72c
D/DeferrableSurface: Surface terminated[total_surfaces=2, used_surfaces=1](U.m@69adf72c}
D/SyncCaptureSessionBase: [x.D0@55ba63c4] getSurface done with results: [null, Surface(ImageReader)]
D/DeferrableSurface: use count-1,  useCount=0 closed=false E.h0@51650883
D/DeferrableSurface: Surface no longer in use[total_surfaces=2, used_surfaces=0](E.h0@51650883}
D/DeferrableSurface: surface closed,  useCount=0 closed=true E.h0@51650883
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](E.h0@51650883}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@4fdfa676}
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Posting surface closed
java.lang.Throwable
	at x.u.u(Unknown Source)
	at O.j.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at E.n.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856 RESET
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Releasing session in state OPENED
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/SyncCaptureSessionBase: [x.D0@60b6a892] getSurface done with results: [null, Surface(ImageReader)]
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Posting surface closed
java.lang.Throwable
	at x.u.u(Unknown Source)
	at O.j.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at E.n.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid: SurfaceView 1440x1080 attached, 1 callbacks: surface created
D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@4fdfa676
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](U.m@4fdfa676}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@5be82d43}
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](E.h0@443dbe42}
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](E.h0@443dbe42}
D/DeferrableSurface: use count+1, useCount=1 E.h0@443dbe42
D/PreviewView: Surface requested by Preview.
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Use case E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856 RESET
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Releasing session in state OPENED
D/UseCaseAttachState: Active and attached use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/SurfaceViewImpl: Wait for new Surface creation.
D/UseCaseAttachState: All use case: [E.K-47a3d508-3205-473d-8454-b34cd14b5b271526305386, E.X-8942ebcc-3dbd-44f5-9e02-8df6dc58cfe1364704856] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
droid: SurfaceView 1440x1080 attached, 1 callbacks: surface created
D/SurfaceViewImpl: Surface created.
D/SurfaceViewImpl: Surface changed. Size: 1440x1080
D/SurfaceViewImpl: Surface set on Preview.
D/SyncCaptureSessionBase: [x.D0@4bc769a7] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/SyncCaptureSessionImpl: [x.D0@4bc769a7] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 E.h0@443dbe42
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](E.h0@241a53ef}
D/DeferrableSurface: use count+1, useCount=1 E.h0@241a53ef
camera2: session with preview, reader 4032x3024 format 0x100
D/SyncCaptureSessionImpl: [x.D0@4bc769a7] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
camera2: camera 0 streaming 1440x1080 to 1 preview(s)
av: surface 2 shows 1440x1080
D/CaptureSession: Issuing capture request.
D/CaptureSession: Skipping capture request with invalid surface: E.h0@51650883
D/CaptureSession: Skipping issuing burst request due to no valid request elements
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 2 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/ImageCapture: takePictureInternal
D/TakePictureManagerImpl: Issue the next TakePictureRequest.
D/Camera2CapturePipeline: createPipeline: captureMode = 1, flashMode = 1, flashType = 0, pipeline tasks = [x.H@12c98519]
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: Trigger AE
D/FocusMeteringControl: triggerAePrecapture
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
D/FocusMeteringControl: triggerAePrecapture: triggering capture request completed
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
av: surface 2 showed 30 frames
D/ConvergenceUtils: checkCaptureResult, AE=CONVERGED AF =PASSIVE_FOCUSED AWB=CONVERGED
D/Camera2CapturePipeline: applyStillCaptureTemplate: templateToModify = -1
D/Camera2CameraImpl: {Camera@40490f00[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
```
