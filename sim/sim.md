SUMMARY: PASS. launched, still running, crash reports 0, steps 1 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.binaryeye (BinaryEye)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.binaryeye: 2348
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-first-run
tap 50% 70% (try 4)
shot 1-after-advanced
shot 2-later
after the steps: still running
fps: no motion seen (376 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:15: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:16: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x6 similar]
sim-console.log:33: objc[2348]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x110088310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-console.log:56: D/QuirkSettingsLoader: QuirkSettings$MetadataHolderService is not found.   [x2 similar]
sim-console.log:123: D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null   [x2 similar]
sim-console.log:124: D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}   [x2 similar]
sim-console.log:150: D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null   [x2 similar]
sim-console.log:151: D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:147: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:202: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: probe on
perf: image FloatingActionButton#7f0900f0 -> ic_action_flash.png
perf: image FloatingActionButton#7f090074 -> ic_action_remove.png
perf: stall 82 ms = app code (taps, posts) 76 ms (inflating 44 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 28 ms (1 views), other 0 ms
perf:   by view class (own ms x calls): FloatingActionButton 28 ms (create 27.6 x2, attach 0.5 x2); DetectorView 8 ms (create 8.5 x1, attach 0.3 x1); PreviewView 1 ms (create 1.6 x1, attach 0.3 x1); Toolbar 1 ms (create 1.0 x1, attach 0.4 x1)
perf: flat views 6, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: image image -> logo.png
perf: first frame 4208 ms after launch, 1215 ms after main()
perf: stall 151 ms = app code (taps, posts) 43 ms (inflating 24 ms, 6 layouts), frame pass 7 ms (measure+layout 2 ms), drawing 87 ms (9 views), other 13 ms
perf: warmed the main font in 153 ms (background, from main())
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (11 views), other 84 ms
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
perf: 4 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 152.3 ms, runtime work 2437 us avg, 7213 us max | so far 1 s drawing, 7 stalls, 5 over 50 ms, longest 152.3 ms, work max 7213 us
perf: warmed 56 view classes in 1 ms (background)
perf: text input warmed in 38 ms
perf: warmed fallback fonts in 1187 ms (background), each ms: 87 67 11 16 6 10 0 11 12 27 2 3 22 2 482 0 3 0
perf: stall 506 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 506 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
perf: touch on android.widget.LinearLayout, which has no touch handler
perf: stall 83 ms = app code (taps, posts) 24 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 56 ms
perf: flat views 17, turned real: children 5, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: tap to frame 149.0 ms (Advanced)
perf: stall 114 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 32 ms (14 views), other 69 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 114.9 ms, runtime work 459 us avg, 459 us max | so far 2 s drawing, 16 stalls, 9 over 50 ms, longest 152.3 ms, work max 7213 us
perf: image FloatingActionButton#7f0900f0 -> ic_action_flash.png
perf: image FloatingActionButton#7f090074 -> ic_action_remove.png
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: stall 105 ms = app code (taps, posts) 76 ms (inflating 14 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (15 views), other 28 ms
perf: stall 304 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304 ms
perf: image FloatingActionButton#7f0900f0 -> ic_action_create.png
perf: 3 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 304.8 ms, runtime work 146 us avg, 283 us max | so far 3 s drawing, 19 stalls, 11 over 50 ms, longest 304.8 ms, work max 7213 us
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## last lines of the app's output
2026-12-22 00:33:53.881 BinaryEye[2348:262044] D/Camera2CameraImpl: {Camera@b297900[id=0]} Skipping Capture Session state check due to current camera state: OPENING and previous session status: false
2026-12-22 00:33:53.882 BinaryEye[2348:262044] D/Camera2CameraImpl: {Camera@b297900[id=0]} Releasing session in state OPENING
2026-12-22 00:33:53.882 BinaryEye[2348:262044] D/UseCaseAttachState: Active and attached use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048] for camera: 0
2026-12-22 00:33:53.882 BinaryEye[2348:262044] D/Camera2CameraImpl: {Camera@b297900[id=0]} Use case u31-1dada897-54ea-4543-9315-d709c6799b57178802432 ACTIVE
2026-12-22 00:33:53.883 BinaryEye[2348:262044] D/UseCaseAttachState: Active and attached use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.883 BinaryEye[2348:262044] D/UseCaseAttachState: Active and attached use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.883 BinaryEye[2348:262044] D/Camera2CameraImpl: {Camera@b297900[id=0]} CameraDevice.onOpened()
2026-12-22 00:33:53.883 BinaryEye[2348:262044] D/Camera2CameraImpl: {Camera@b297900[id=0]} Transitioning camera internal state: OPENING --> OPENED
2026-12-22 00:33:53.883 BinaryEye[2348:262044] D/CameraStateRegistry: Recalculating open cameras:
Camera                                       State                 
-------------------------------------------------------------------
Camera@b297900[id=0]                         OPEN                  
Camera@b297800[id=1]                         UNKNOWN               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
2026-12-22 00:33:53.884 BinaryEye[2348:262044] D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
2026-12-22 00:33:53.884 BinaryEye[2348:262044] D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
2026-12-22 00:33:53.884 BinaryEye[2348:262044] D/UseCaseAttachState: All use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.885 BinaryEye[2348:262044] D/UseCaseAttachState: Active and attached use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.885 BinaryEye[2348:262044] D/SyncCaptureSessionBase: [rl1@f4cc0c0] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
2026-12-22 00:33:53.886 BinaryEye[2348:262044] D/CaptureSession: Opening capture session.
2026-12-22 00:33:53.886 BinaryEye[2348:262044] D/Camera2CaptureRequestBuilder: template type = 1
2026-12-22 00:33:53.886 BinaryEye[2348:262044] D/SyncCaptureSessionImpl: [rl1@f4cc0c0] start openCaptureSession
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/DeferrableSurface: use count+1, useCount=2 lj0@b226a80
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](lj0@b1334d0}
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/DeferrableSurface: use count+1, useCount=1 lj0@b1334d0
2026-12-22 00:33:53.887 BinaryEye[2348:262044] camera2: session with preview, reader 1920x1080 format 0x23
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/SyncCaptureSessionImpl: [rl1@f4cc0c0] Session onConfigured()
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/CaptureSession: Attempting to send capture request onConfigured
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/CaptureSession: Issuing request for session.
2026-12-22 00:33:53.887 BinaryEye[2348:262044] D/Camera2CaptureRequestBuilder: createCaptureRequest
2026-12-22 00:33:53.888 BinaryEye[2348:262044] camera2: camera 0 streaming 1920x1080 to 1 preview(s)
2026-12-22 00:33:53.888 BinaryEye[2348:262044] D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
2026-12-22 00:33:53.889 BinaryEye[2348:262044] D/CaptureSession: CameraCaptureSession.onReady() OPENED
2026-12-22 00:33:53.915 BinaryEye[2348:261886] D/StreamStateObserver: Update Preview stream state to STREAMING
I/lx-jni: native first called: Java_de_markusfisch_android_zxingcpp_ZxingCpp_readYBuffer
2026-12-22 00:33:53.929 BinaryEye[2348:247752] av: surface showed 1 frames
2026-12-22 00:33:54.150 BinaryEye[2348:247752] perf: 3 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 304.8 ms, runtime work 146 us avg, 283 us max | so far 3 s drawing, 19 stalls, 11 over 50 ms, longest 304.8 ms, work max 7213 us
2026-12-22 00:34:03.872 BinaryEye[2348:247752] av: surface showed 300 frames
2026-12-22 00:34:45.136 BinaryEye[2348:247752] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## app's system log (last lines, full in sim-applog.log)
Open count: 1 (Max allowed: 1)
2026-12-22 00:33:53.884 Df BinaryEye[2348:3ff9c] D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
2026-12-22 00:33:53.884 Df BinaryEye[2348:3ff9c] D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
2026-12-22 00:33:53.884 Df BinaryEye[2348:3ff9c] D/UseCaseAttachState: All use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.885 Df BinaryEye[2348:3ff9c] D/UseCaseAttachState: Active and attached use case: [ki0-06fb7882-8cba-4c5a-8bda-12e9561c3c4c178802048, u31-1dada897-54ea-4543-9315-d709c6799b57178802432] for camera: 0
2026-12-22 00:33:53.885 Df BinaryEye[2348:3ff9c] D/SyncCaptureSessionBase: [rl1@f4cc0c0] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
2026-12-22 00:33:53.885 Df BinaryEye[2348:3ff9c] D/CaptureSession: Opening capture session.
2026-12-22 00:33:53.886 Df BinaryEye[2348:3ff9c] D/Camera2CaptureRequestBuilder: template type = 1
2026-12-22 00:33:53.886 Df BinaryEye[2348:3ff9c] D/SyncCaptureSessionImpl: [rl1@f4cc0c0] start openCaptureSession
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/DeferrableSurface: use count+1, useCount=2 lj0@b226a80
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](lj0@b1334d0}
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/DeferrableSurface: use count+1, useCount=1 lj0@b1334d0
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] camera2: session with preview, reader 1920x1080 format 0x23
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/SyncCaptureSessionImpl: [rl1@f4cc0c0] Session onConfigured()
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/CaptureSession: Attempting to send capture request onConfigured
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/CaptureSession: Issuing request for session.
2026-12-22 00:33:53.887 Df BinaryEye[2348:3ff9c] D/Camera2CaptureRequestBuilder: createCaptureRequest
2026-12-22 00:33:53.888 Df BinaryEye[2348:3ff9c] camera2: camera 0 streaming 1920x1080 to 1 preview(s)
2026-12-22 00:33:53.888 Df BinaryEye[2348:3ff9c] D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
2026-12-22 00:33:53.889 Df BinaryEye[2348:3ff9c] D/CaptureSession: CameraCaptureSession.onReady() OPENED
2026-12-22 00:33:53.915 Df BinaryEye[2348:3fefe] D/StreamStateObserver: Update Preview stream state to STREAMING
2026-12-22 00:33:53.929 Df BinaryEye[2348:3c7c8] av: surface showed 1 frames
2026-12-22 00:33:54.150 Df BinaryEye[2348:3c7c8] perf: 3 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 304.8 ms, runtime work 146 us avg, 283 us max | so far 3 s drawing, 19 stalls, 11 over 50 ms, longest 304.8 ms, work max 7213 us
2026-12-22 00:34:03.872 Df BinaryEye[2348:3c7c8] av: surface showed 300 frames
2026-12-22 00:34:45.133 Df BinaryEye[2348:3c7c8] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+12s installed
+14s launched
+63s watched 45s
+63s input tool ready
+126s steps done
+174s recording turned into GIF and contact sheet
+180s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0
[+8s] Pillow ready
[+19s] frames.swift compiled
[+19s] all ready
