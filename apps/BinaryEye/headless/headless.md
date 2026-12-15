SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Advanced' -> the app closed its screen; error: droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 12

## Errors after taps (first line of each)
- droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-9: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-10: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-11: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-12: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.13 ms, 25 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.binaryeye density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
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
D/DynamicRangeResolver: Resolved dynamic range for use case q01-b0fa11bd-f12e-4ecf-b507-96373a54ab41 to no compatible HDR dynamic ranges.
DynamicRange@5d1659ea{encoding=UNSPECIFIED, bitDepth=0}
->
DynamicRange@25bc0606{encoding=SDR, bitDepth=8}
D/CameraQuirks: camera2 CameraQuirks = 
D/CameraQuirks: camera2 CameraQuirks = 
D/DeferrableSurface: Surface created[total_surfaces=1, used_surfaces=0](zg1@1522d8a0}
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](ng0@55342f40}
D/DeferrableSurface: New surface in use[total_surfaces=2, used_surfaces=1](ng0@55342f40}
D/DeferrableSurface: use count+1, useCount=1 ng0@55342f40
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=1](ng0@6035b93b}
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168 INACTIVE
D/DeferrableSurface: surface closed,  useCount=1 closed=true ng0@55342f40
D/DeferrableSurface: surface closed,  useCount=0 closed=true zg1@1522d8a0
D/DeferrableSurface: Surface terminated[total_surfaces=2, used_surfaces=1](zg1@1522d8a0}
D/DeferrableSurface: use count-1,  useCount=0 closed=true ng0@55342f40
D/DeferrableSurface: Surface no longer in use[total_surfaces=2, used_surfaces=0](ng0@55342f40}
D/DeferrableSurface: Surface terminated[total_surfaces=1, used_surfaces=0](ng0@55342f40}
D/DeviceQuirks: core DeviceQuirks = SurfaceOrderQuirk
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/DeferrableSurface: Surface created[total_surfaces=2, used_surfaces=0](zg1@607fbe09}
D/DeferrableSurface: Surface created[total_surfaces=3, used_surfaces=0](ng0@40cb698e}
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292 ACTIVE
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=1](ng0@40cb698e}
D/DeferrableSurface: use count+1, useCount=1 ng0@40cb698e
D/UseCaseAttachState: Active and attached use case: [] for camera: 0
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use cases [q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168, nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292] now ATTACHED
D/Camera2CameraControlImp: setActive: isActive = true
D/UseCaseAttachState: All use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292] for camera: 0
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Resetting Capture Session
D/PreviewView: Surface requested by Preview.
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Skipping Capture Session state check due to current camera state: INITIALIZED and previous session status: false
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Releasing session in state INITIALIZED
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Attempting to force open the camera.
D/CameraStateRegistry: tryOpenCamera(Camera@24ad163b[id=0]) [Available Cameras: 1, Already Open: false (Previous state: null)] --> SUCCESS
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@fb08900[id=1]                         UNKNOWN               
Camera@24ad163b[id=0]                        OPENING               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Opening camera.
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Transitioning camera internal state: INITIALIZED --> OPENING
D/DeviceQuirks: view DeviceQuirks = 
D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}
D/UseCaseAttachState: All use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
av: camera 0 opened (test pattern)
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168 INACTIVE
D/SurfaceViewImpl: Surface created.
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292] for camera: 0
D/SurfaceViewImpl: Surface changed. Size: 1920x1080
D/PreviewView: Preview transformation info updated. TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=90, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false}
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292 ACTIVE
D/PreviewTransform: Transformation info set: TransformationInfo{getCropRect=Rect(0, 0 - 1920, 1080), getRotationDegrees=90, getTargetRotation=-1, hasCameraTransform=true, getSensorToBufferTransform=Matrix[0.47619054, -0.0, -5.8128728E-5, -0.0, 0.47619054, -180.00003, 0.0, 0.0, 1.0], isMirroring=false} 1920x1080 false
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292] for camera: 0
camera2: camera 0 (test pattern) opened
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168 RESET
D/SurfaceViewImpl: Surface set on Preview.
D/UseCaseAttachState: All use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Resetting Capture Session
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Skipping Capture Session state check due to current camera state: OPENING and previous session status: false
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Releasing session in state OPENING
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292] for camera: 0
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Use case q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168 ACTIVE
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/UseCaseAttachState: Active and attached use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} CameraDevice.onOpened()
D/Camera2CameraImpl: {Camera@24ad163b[id=0]} Transitioning camera internal state: OPENING --> OPENED
D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@fb08900[id=1]                         UNKNOWN               
Camera@24ad163b[id=0]                        OPEN                  
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
D/UseCaseAttachState: All use case: [nf0-473f328a-077d-4faf-b551-ec0e2ab09248191945292, q01-b0fa11bd-f12e-4ecf-b507-96373a54ab411894758168] for camera: 0
D/SyncCaptureSessionBase: [th1@312ddb54] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
D/CaptureSession: Opening capture session.
D/Camera2CaptureRequestBuilder: template type = 1
D/SyncCaptureSessionImpl: [th1@312ddb54] start openCaptureSession
D/DeferrableSurface: use count+1, useCount=2 ng0@40cb698e
D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](ng0@6035b93b}
D/DeferrableSurface: use count+1, useCount=1 ng0@6035b93b
camera2: session with preview, reader 1920x1080 format 0x23
D/SyncCaptureSessionImpl: [th1@312ddb54] Session onConfigured()
D/CaptureSession: Attempting to send capture request onConfigured
D/CaptureSession: Issuing request for session.
D/Camera2CaptureRequestBuilder: createCaptureRequest
camera2: camera 0 streaming 1920x1080 to 1 preview(s)
av: surface 0 shows 1920x1080
D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
D/CaptureSession: CameraCaptureSession.onReady() OPENED
av: surface 0 showed 1 frames
D/StreamStateObserver: Update Preview stream state to STREAMING
droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-9: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-10: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-11: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

droid-crash: uncaught on pool-3-thread-12: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
	at oj.b(Unknown Source)
	at oj.b(Unknown Source)
	at of0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "pool-3-thread-1"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.markusfisch.android.zxingcpp.ZxingCpp.<clinit>(Unknown Source)
	... 6 more

```
