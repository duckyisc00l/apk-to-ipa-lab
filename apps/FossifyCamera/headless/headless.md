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
- full relayout: 0.8 ms, 55 views measured
- one-view relayout: 0.72 ms, 38 views measured

## Notes (system actions)

## Log (last 200 lines)
```
E/CapabilitiesByQuality: No supported EncoderProfiles
D/DeferrableSurface: Surface no longer in use[total_surfaces=1, used_surfaces=0](E.h0@5c77053b}
W/RecorderVideoCapabilities: Camera EncoderProfilesProvider doesn't contain any supported Quality.
D/DeferrableSurface: Surface terminated[total_surfaces=0, used_surfaces=0](E.h0@5c77053b}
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

D/ResolvedFeatureGroup: resolveFeatureGroup: sessionConfig = E.P@5d8445d7, lensFacing = 1
D/CameraUseCaseAdapter: addUseCases: appUseCasesToAdd = [Preview:E.X-6790e42e-9ad6-4d74-b341-ff341f143ac0, ImageCapture:E.K-806ac36f-664b-41b0-b0f3-55dce0988e77], featureGroup = null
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
D/Recorder: Using supported quality of ConstantQuality{value=-1, highSpeedValue=-1, name=NONE, typicalSizes=[]} for surface size 1920x1080
D/Recorder: mResolvedEncoderProfiles = null
D/Recorder: Try to safely release video encoder: null
D/VideoEncoderSession: closeInternal in RELEASED state, No-op
W/Recorder: Ignore the SurfaceRequest E.k0@5769e7ae isServiced: true VideoEncoderSession: VideoEncoderSession@1015488331 for SURFACE_REQUEST_NOT_CONFIGURED has been configured with a persistent in-progress recording.
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use cases [E.X-99a6f49a-8d05-42dc-8c62-9bdd2682606b600017090, e0.T-5a2a0475-f942-4565-831a-4838b65d23771215029765] now DETACHED for camera
D/UseCaseAttachState: All use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Releasing session in state OPENED
D/Camera2CameraControlImp: setActive: isActive = false
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
W/Camera2CameraImpl: Unable to find a repeating surface to attach to CaptureConfig
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-6790e42e-9ad6-4d74-b341-ff341f143ac0
D/SupportedOutputSizesCollector: useCaseConfig = K.B0@384fc774, candidateSizes = [1920x1080, 1440x1080, 1280x720, 640x480]
D/VideoUsageControl: resetDirectly: mVideoUsage reset!
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Closing camera.
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Transitioning camera internal state: OPENED --> CLOSING
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-806ac36f-664b-41b0-b0f3-55dce0988e77
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@3795c814[id=1]                        UNKNOWN               
Camera@68acc141[id=0]                        CLOSING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/SupportedOutputSizesCollector: useCaseConfig = K.j0@e3cee7b, candidateSizes = [4032x3024, 1920x1080, 1440x1080, 1280x720, 640x480]
D/CameraStateMachine: New public camera state CameraState{type=CLOSING, error=null} from CLOSING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSING, error=null}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Skipping Capture Session state check due to current camera state: CLOSING and previous session status: false
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Releasing session in state CLOSING
D/Camera2CameraImpl: {Camera@68acc141[id=0]} closing camera
D/DynamicRangeResolver: Resolved dynamic range for use case E.X-6790e42e-9ad6-4d74-b341-ff341f143ac0 to no compatible HDR dynamic ranges.
DynamicRange@4ba302e0{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@57ac5227{encoding=SDR, bitDepth=8}
D/SupportedSurfaceCombination: resolvedDynamicRanges = {K.j0@e3cee7b=DynamicRange@57ac5227{encoding=SDR, bitDepth=8}, K.B0@384fc774=DynamicRange@57ac5227{encoding=SDR, bitDepth=8}}
D/SyncCaptureSessionBase: [x.D0@2209cac6] getSurface done with results: [Surface(SurfaceView), null]
D/SupportedSurfaceCombination: getSuggestedStreamSpecifications: isPreviewStabilizationOn = false, mIsPreviewStabilizationSupported = false, isFeatureComboInvocation = false
D/SupportedSurfaceCombination: resolveSpecsByCheckingMethod: checkingMethod = WITHOUT_FEATURE_COMBO
D/SupportedSurfaceCombination: resolveSpecsBySettings: featureSettings = FeatureSettings{getCameraMode=0, hasVideoCapture=false, getRequiredMaxBitDepth=8, isPreviewStabilizationOn=false, isUltraHdrOn=false, isHighSpeedOn=false, isFeatureComboInvocation=false, requiresFeatureComboQuery=false, getTargetFpsRange=[0, 0], isStrictFpsRequired=false}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} CameraDevice.onClosed()
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Transitioning camera internal state: CLOSING --> INITIALIZED
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@3795c814[id=1]                        UNKNOWN               
Camera@68acc141[id=0]                        CLOSED                
-------------------------------------------------------------------
Open count: 0 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=CLOSED, error=null} from CLOSED and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSED, error=null}
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/SupportedSurfaceCombination: resolveSpecsBySettings: bestSizesAndFps = BestSizesAndMaxFpsForConfigs{bestSizes=[4032x3024, 1440x1080], bestSizesForStreamUseCase=null, maxFpsForBestSizes=30, maxFpsForStreamUseCase=2147483647, maxFpsForAllSizes=2147483647}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Unable to configure camera cancelled
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = Preview:E.X-6790e42e-9ad6-4d74-b341-ff341f143ac0
D/Preview: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=1440x1080, originalConfiguredResolution=1440x1080, dynamicRange=DynamicRange@57ac5227{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@71e9a896, zslDisabled=false}, secondaryStreamSpec null
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](U.m@6b9267b}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](E.h0@5af9926a}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](E.h0@5af9926a}
D/DeferrableSurface: use count+1, useCount=1 E.h0@5af9926a
D/UseCase: applyFeaturesToConfig: mFeatureGroup = null, this = ImageCapture:E.K-806ac36f-664b-41b0-b0f3-55dce0988e77
D/ImageCapture: onSuggestedStreamSpecUpdated: primaryStreamSpec = StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@57ac5227{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@69adf72c, zslDisabled=false}, secondaryStreamSpec null
D/ImageCapture: createPipeline(cameraId: 0, streamSpec: StreamSpec{resolution=4032x3024, originalConfiguredResolution=4032x3024, dynamicRange=DynamicRange@57ac5227{encoding=SDR, bitDepth=8}, sessionType=0, expectedFrameRateRange=[0, 0], implementationOptions=w.a@69adf72c, zslDisabled=false})
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](E.h0@797501a}
D/ImageCapture: onCameraControlReady
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/ImageCapture: setFlashMode: flashMode = 1
D/Camera2CameraControlImp: setFlashMode: mFlashMode = 1
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789 ACTIVE
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use cases [E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398, E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@68acc141[id=0]) [Available Cameras: 1, Already Open: false (Previous state: CLOSED)] --> SUCCESS
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@3795c814[id=1]                        UNKNOWN               
Camera@68acc141[id=0]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Opening camera.
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Transitioning camera internal state: INITIALIZED --> OPENING
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
av: camera 0 opened (test pattern)
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789 ACTIVE
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/SurfaceViewImpl: Safe to release surface.
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Issue capture request
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/PreviewView: Surface requested by Preview.
D/SurfaceViewImpl: Surface destroyed.
D/SurfaceViewImpl: Surface closed E.k0@13006998
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
camera2: camera 0 (test pattern) opened
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} CameraDevice.onOpened()
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Transitioning camera internal state: OPENING --> OPENED
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@3795c814[id=1]                        UNKNOWN               
Camera@68acc141[id=0]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@6b9267b
D/DeferrableSurface: Surface terminated[total_surfaces=2, used_surfaces=1](U.m@6b9267b}
D/SyncCaptureSessionBase: [x.D0@2c9d7464] getSurface done with results: [null, Surface(ImageReader)]
D/DeferrableSurface: use count-1,  useCount=0 closed=false E.h0@5af9926a
D/DeferrableSurface: Surface no longer in use[total_surfaces=2, used_surfaces=0](E.h0@5af9926a}
D/DeferrableSurface: surface closed,  useCount=0 closed=true E.h0@5af9926a
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](E.h0@5af9926a}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@2ef8a8c3}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Posting surface closed
java.lang.Throwable
	at x.u.u(Unknown Source)
	at O.j.run(Unknown Source)
	at A3.d.a(Unknown Source)
	at A3.d.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at E.n.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/DeferrableSurface: surface closed,  useCount=0 closed=true U.m@2ef8a8c3
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398 RESET
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](U.m@2ef8a8c3}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](U.m@63fd4873}
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Releasing session in state OPENED
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](E.h0@7957dc72}
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](E.h0@7957dc72}
D/DeferrableSurface: use count+1, useCount=1 E.h0@7957dc72
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/PreviewView: Surface requested by Preview.
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Use case E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398 RESET
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 172 - 1440, 908), getRotationDegrees=90, getTargetRotation=0, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.35714287, -0.0, -0.0, -0.0, 0.35714287, -0.0, 0.0, 0.0, 1.0], isMirroring=false} 1440x1080 false
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Resetting Capture Session
D/SurfaceViewImpl: Wait for new Surface creation.
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Releasing session in state OPENED
D/UseCaseAttachState: Active and attached use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/UseCaseAttachState: All use case: [E.K-806ac36f-664b-41b0-b0f3-55dce0988e771658487789, E.X-6790e42e-9ad6-4d74-b341-ff341f143ac01118414398] for camera: 0
D/StreamUseCaseUtil: populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = {}
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Unable to configure camera cancelled
D/SurfaceViewImpl: Surface created.
D/SurfaceViewImpl: Surface changed. Size: 1440x1080
D/SurfaceViewImpl: Surface set on Preview.
D/SyncCaptureSessionBase: [x.D0@3faee537] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/SyncCaptureSessionImpl: [x.D0@3faee537] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 E.h0@7957dc72
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](E.h0@797501a}
D/DeferrableSurface: use count+1, useCount=1 E.h0@797501a
camera2: session with preview, reader 4032x3024 format 0x100
D/SyncCaptureSessionImpl: [x.D0@3faee537] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
camera2: camera 0 streaming 1440x1080 to 1 preview(s)
av: surface 1 shows 1440x1080
D/CaptureSession: Issuing capture request.
D/CaptureSession: Skipping capture request with invalid surface: E.h0@5af9926a
D/CaptureSession: Skipping issuing burst request due to no valid request elements
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 1 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
D/StreamStateObserver: Update Preview stream state to STREAMING
av: surface 1 showed 30 frames
D/ImageCapture: takePictureInternal
D/TakePictureManagerImpl: Issue the next TakePictureRequest.
D/Camera2CapturePipeline: createPipeline: captureMode = 1, flashMode = 1, flashType = 0, pipeline tasks = [x.H@4f37c839]
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: isFlashRequired: flashMode = 1
D/Camera2CapturePipeline: Trigger AE
D/FocusMeteringControl: triggerAePrecapture
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
D/FocusMeteringControl: triggerAePrecapture: triggering capture request completed
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
D/ConvergenceUtils: checkCaptureResult, AE=SEARCHING AF =PASSIVE_FOCUSED AWB=CONVERGED
D/ConvergenceUtils: checkCaptureResult, AE=CONVERGED AF =PASSIVE_FOCUSED AWB=CONVERGED
D/Camera2CapturePipeline: applyStillCaptureTemplate: templateToModify = -1
D/Camera2CameraImpl: {Camera@68acc141[id=0]} Issue capture request
D/CaptureSession: Issuing capture request.
D/Camera2CaptureRequestBuilder: createCaptureRequest
D/Camera2CaptureRequestBuilder: applyAeFpsRange: expectedFrameRateRange = [0, 0]
D/Camera2CaptureRequestBuilder: applyVideoStabilization: mode = null
```
