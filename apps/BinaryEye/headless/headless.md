SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Advanced' -> the app closed its screen
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.09 ms, 25 views measured

## Speed on the bench (taps)
- tap response: median 48.1 ms, worst 48.1 ms over 1 taps
- frame rate after taps: 57.3 fps (4 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.binaryeye density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/QuirkSettingsLoader: QuirkSettings$MetadataHolderService is not found.
D/CameraX: QuirkSettings from app metadata: null
D/CameraX: QuirkSettings by default: QuirkSettings{enabledWhenDeviceHasQuirk=true, forceEnabledQuirks=[], forceDisabledQuirks=[]}
D/DeviceQuirks: camera2 DeviceQuirks = 
av: video writer /tmp/probe.mp4 30 fps, turned 0
D/CameraRepository: Added camera: 0
D/CameraQuirks: camera2 CameraQuirks = 
I/Camera2CameraInfo: Device Level: INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED
D/CameraRepository: Added camera: 1
D/CameraQuirks: camera2 CameraQuirks = 
I/Camera2CameraInfo: Device Level: INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED
D/CameraValidator: Verifying camera lens facing on iphone, lensFacingInteger: null
D/DynamicRangeResolver: Resolved dynamic range for use case x31-07f0980e-f208-4b6b-bbeb-5b205bb70996 to no compatible HDR dynamic ranges.
DynamicRange@328cf0e1{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@2fc0cc3{encoding=SDR, bitDepth=8}
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](bl1@19ae6bb}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](oj0@56bca85b}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](oj0@56bca85b}
D/DeferrableSurface: use count+1, useCount=1 oj0@56bca85b
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](oj0@6f2cb653}
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937 INACTIVE
D/DeferrableSurface: surface closed,  useCount=1 closed=true oj0@56bca85b
D/DeferrableSurface: surface closed,  useCount=0 closed=true bl1@19ae6bb
D/DeferrableSurface: Surface terminated[total_surfaces=2, used_surfaces=1](bl1@19ae6bb}
D/DeferrableSurface: use count-1,  useCount=0 closed=true oj0@56bca85b
D/DeferrableSurface: Surface no longer in use[total_surfaces=2, used_surfaces=0](oj0@56bca85b}
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](oj0@56bca85b}
D/DeviceQuirks: core DeviceQuirks = SurfaceOrderQuirk
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](bl1@3f053c80}
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](oj0@13c3c1e1}
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925 ACTIVE
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](oj0@13c3c1e1}
D/DeferrableSurface: use count+1, useCount=1 oj0@13c3c1e1
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use cases [x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937, ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
D/PreviewView: Surface requested by Preview.
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@1957ad29[id=0]) [Available Cameras: 1, Already Open: false (Previous state: null)] --> SUCCESS
D/DeviceQuirks: view DeviceQuirks = 
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@129e3419[id=1]                        UNKNOWN               
Camera@1957ad29[id=0]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Opening camera.
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Transitioning camera internal state: INITIALIZED --> OPENING
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/UseCaseAttachState: All use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
av: camera 0 opened (test pattern)
droid: SurfaceView 1920x1080 attached, 1 callbacks: surface created
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937 INACTIVE
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=90, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false}
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=90, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false} 1920x1080 false
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925 ACTIVE
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925] for camera: 0
D/SurfaceViewImpl: Wait for new Surface creation.
camera2: camera 0 (test pattern) opened
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937 RESET
D/UseCaseAttachState: All use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Skipping Capture Session state check due to current camera state: OPENING and previous session status: false
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Releasing session in state OPENING
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Use case x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937 ACTIVE
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} CameraDevice.onOpened()
D/Camera2CameraImpl: {Camera@1957ad29[id=0]} Transitioning camera internal state: OPENING --> OPENED
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@129e3419[id=1]                        UNKNOWN               
Camera@1957ad29[id=0]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
D/UseCaseAttachState: Active and attached use case: [ni0-855e819c-b586-4e01-9a89-b67761dc1c6c2002174925, x31-07f0980e-f208-4b6b-bbeb-5b205bb709961966670937] for camera: 0
droid: SurfaceView 1920x1080 attached, 1 callbacks: surface created
D/SurfaceViewImpl: Surface created.
D/SurfaceViewImpl: Surface changed. Size: 1920x1080
D/SurfaceViewImpl: Surface set on Preview.
D/SyncCaptureSessionBase: [ul1@6c34fcbf] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/SyncCaptureSessionImpl: [ul1@6c34fcbf] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 oj0@13c3c1e1
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](oj0@6f2cb653}
D/DeferrableSurface: use count+1, useCount=1 oj0@6f2cb653
camera2: session with preview, reader 1920x1080 format 0x23
D/SyncCaptureSessionImpl: [ul1@6c34fcbf] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
camera2: camera 0 streaming 1920x1080 to 1 preview(s)
av: surface 0 shows 1920x1080
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 0 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
av: surface 0 showed 30 frames
```
