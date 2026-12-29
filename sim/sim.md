SUMMARY: PASS. launched, still running, crash reports 0, steps 6 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.binaryeyelife (BinaryEyeLife)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.binaryeyelife: 89555
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-first-run
ui 0-first-run: Binary Eye | Welcome! | Advanced | I would like to check the read content and open it manually. | Simple | I just want to read barcodes and have them opened immediatel | Vertical scroll bar, 1 page | 0%
trytap "Advanced": not there
trytap "OK": not there
shot 1-camera-prompt
ui 1-camera-prompt: SBSwitcherWindow:Main | AppSwitcherContentView | Binary Eye | card:com.duckyisc00l.binaryeyelife:sceneID:com.duckyisc00l.b | 10:01 AM | Cellular | No signal | SSID, 3 of 3 Wi-Fi bars | 3 of 3 Wi-Fi bars | 100% battery power | Not charging | “Binary Eye” would like to access the Camera. | /Users/runner/Library/Developer/CoreSimulator/Devices/2842AD | Binary Eye uses the camera to take photos and videos you cho | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Don’t Allow | Allow
trytap "Allow" (at 275 552) (try 5)
shot 2-after-prompt
logexpect "camera prompt answered": PASS
away (Settings to the front)
back
  back: the same process (89555), not restarted
shot 3-back
relaunch
shot 4-relaunched
ui 4-relaunched: Binary Eye | Cancel sequence | Scan code | History | Compose barcode | 0 | Toggle flash
update (version 1.77.4.1 installed over the running app)
  update: data folder MOVED: D80F1B3C-2B62-4A4F-9503-D6728C3AE284 -> 4A4B0778-678E-4E7B-8010-47D592ECFE3B
start after the update
shot 5-updated
ui 5-updated: Binary Eye | Cancel sequence | Scan code | History | Compose barcode | 0 | Toggle flash
after the steps: still running
fps: median 8, p10 4, best 21 over 6 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
memory over 2 min: 320 MB at the start, 483 MB after start-up, 483 MB at the end, peak 584 MB; growth +0.0 MB per 10 min after start-up (steady)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x6 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x6 similar]
sim-console.log:20: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x6 similar]
sim-console.log:21: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x10 similar]
sim-console.log:40: objc[89555]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x10fa00310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt   [x3 similar]
sim-console.log:148: D/QuirkSettingsLoader: QuirkSettings$MetadataHolderService is not found.   [x6 similar]
sim-console.log:214: D/CameraStateMachine: New public camera state CameraState{type=OPENING, error=null} from OPENING and null   [x12 similar]
sim-console.log:215: D/CameraStateMachine: Publishing new public camera state CameraState{type=OPENING, error=null}   [x10 similar]
sim-console.log:241: D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null   [x10 similar]
sim-console.log:242: D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}   [x10 similar]
sim-console.log:298: D/CameraStateMachine: New public camera state CameraState{type=CLOSING, error=null} from CLOSING and null   [x4 similar]
sim-console.log:299: D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSING, error=null}   [x4 similar]
sim-console.log:357: D/Camera2CameraImpl: {Camera@b449c00[id=0]} Unable to configure camera cancelled   [x2 similar]
sim-console.log:457: D/CameraStateMachine: New public camera state CameraState{type=CLOSED, error=null} from CLOSED and null   [x2 similar]
sim-console.log:458: D/CameraStateMachine: Publishing new public camera state CameraState{type=CLOSED, error=null}   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices   [x3 similar]
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc   [x3 similar]
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.   [x3 similar]
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x3 similar]
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x3 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image FloatingActionButton#7f0900f0 -> ic_action_flash.png
perf: image FloatingActionButton#7f090074 -> ic_action_remove.png
perf: stall 62 ms = app code (taps, posts) 58 ms (inflating 14 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 24 ms (1 views), other 0 ms
perf: flat views 6, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: image image -> logo.png
perf: first frame 2383 ms after launch, 754 ms after main()
perf: startup (ms after main): app delegate 62, didFinishLaunching 193, native libraries 219, droid start 338, Application made 338, providers 348, Application.onCreate 392, window 409, SplashActivity.onCreate 594, CameraActivity resumed 654, CameraActivity.onCreate 654, WelcomeActivity resumed 739, WelcomeActivity.onCreate 739, first frame 754
perf: stall 98 ms = app code (taps, posts) 45 ms (inflating 28 ms, 6 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 50 ms (9 views), other 1 ms
perf: warmed the main font in 80 ms (background, from main())
perf: 8 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 98.6 ms, runtime work 82 us avg, 230 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 98.6 ms, work max 230 us
perf: warmed 56 view classes in 1 ms (background)
perf: warmed fallback fonts in 746 ms (background), each ms: 128 82 26 23 8 14 5 3 1 23 2 2 18 2 0 1 0 0
perf: text input warmed in 18 ms
perf: startup at 15 s (ms after main): app delegate 62, didFinishLaunching 193, native libraries 219, droid start 338, Application made 338, providers 348, Application.onCreate 392, window 409, SplashActivity.onCreate 594, CameraActivity resumed 654, CameraActivity.onCreate 654, WelcomeActivity resumed 739, WelcomeActivity.onCreate 739, text input warmed 5436
perf: touch on android.widget.LinearLayout, which has no touch handler
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 50 ms
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: flat views 17, turned real: children 5, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image FloatingActionButton#7f0900f0 -> ic_action_flash.png
perf: image FloatingActionButton#7f090074 -> ic_action_remove.png
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: tap to frame 236.3 ms (Advanced)
perf: stall 174 ms = app code (taps, posts) 138 ms (inflating 15 ms, 6 layouts), frame pass 26 ms (measure+layout 26 ms), drawing 10 ms (15 views), other 0 ms
perf: 2 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 174.2 ms, runtime work 26153 us avg, 26153 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 174.2 ms, work max 26153 us
perf: 8 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 87 us avg, 484 us max | so far 3 s drawing, 10 stalls, 4 over 50 ms, longest 174.2 ms, work max 26153 us
perf: stall 137 ms = app code (taps, posts) 134 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: image FloatingActionButton#7f0900f0 -> ic_action_create.png
perf: flat views 24, turned real: children 7, touches 2, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 8 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 137.7 ms, runtime work 275 us avg, 1187 us max | so far 4 s drawing, 15 stalls, 6 over 50 ms, longest 174.2 ms, work max 26153 us
perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 148 us avg, 943 us max | so far 5 s drawing, 15 stalls, 6 over 50 ms, longest 174.2 ms, work max 26153 us
perf: stall 271 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 271 ms
perf: stall 172 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 172 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 203 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 203 ms
perf: stall 194 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 194 ms
perf: stall 191 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 191 ms
perf: stall 199 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 199 ms
perf: stall 183 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 183 ms
perf: stall 201 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 201 ms
perf: stall 197 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 197 ms
perf: stall 201 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 201 ms
perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
perf: stall 201 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 201 ms
perf: stall 133 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 133 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 199 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 199 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 197 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 197 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 88 ms
perf: stall 204 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 204 ms
perf: stall 171 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 171 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 131 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 131 ms
perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
perf: stall 197 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 197 ms
perf: stall 203 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 203 ms
perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 2027 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2027 ms
perf: 10 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 35.0 ms, runtime work 435 us avg, 3452 us max | so far 6 s drawing, 51 stalls, 40 over 50 ms, longest 174.2 ms, work max 26153 us
perf: probe on
perf: image FloatingActionButton#7f0900f0 -> ic_action_flash.png
perf: image FloatingActionButton#7f090074 -> ic_action_remove.png
perf: first text measure on the main thread 0 ms
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: flat views 8, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 125084 ms after launch, 985 ms after main()
perf: startup (ms after main): app delegate 75, didFinishLaunching 265, native libraries 275, droid start 470, Application made 470, providers 480, Application.onCreate 492, window 510, SplashActivity.onCreate 855, CameraActivity resumed 979, CameraActivity.onCreate 979, first frame 985
perf: stall 130 ms = app code (taps, posts) 126 ms (inflating 11 ms, 6 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 60 ms (1 views), other 0 ms
## last lines of the app's output
-------------------------------------------------------------------
Camera@f449700[id=0]                         OPEN                  
Camera@12c67f00[id=1]                        UNKNOWN               
-------------------------------------------------------------------
Open count: 1 (Max allowed: 1)
2026-12-29 10:03:05.079 BinaryEyeLife[97821:950604] D/CameraStateMachine: New public camera state CameraState{type=OPEN, error=null} from OPEN and null
2026-12-29 10:03:05.079 BinaryEyeLife[97821:950604] D/CameraStateMachine: Publishing new public camera state CameraState{type=OPEN, error=null}
2026-12-29 10:03:05.080 BinaryEyeLife[97821:950604] D/UseCaseAttachState: All use case: [ni0-554c7693-ce5c-412a-8851-b3c7ee50a568319410752, x31-3f08298d-6fba-4db4-8c93-401acc673f27319411136] for camera: 0
2026-12-29 10:03:05.177 BinaryEyeLife[97821:950240] droid: SurfaceView 1920x1080 attached, 1 callbacks: surface created
2026-12-29 10:03:05.177 BinaryEyeLife[97821:950240] D/SurfaceViewImpl: Surface created.
2026-12-29 10:03:05.178 BinaryEyeLife[97821:950240] D/SurfaceViewImpl: Surface changed. Size: 1920x1080
2026-12-29 10:03:05.178 BinaryEyeLife[97821:950240] D/SurfaceViewImpl: Surface set on Preview.
2026-12-29 10:03:05.180 BinaryEyeLife[97821:950643] D/SyncCaptureSessionBase: [ul1@12c643c0] getSurface done with results: [Surface(SurfaceView), Surface(ImageReader)]
2026-12-29 10:03:05.180 BinaryEyeLife[97821:950643] D/CaptureSession: Opening capture session.
2026-12-29 10:03:05.181 BinaryEyeLife[97821:950643] D/Camera2CaptureRequestBuilder: template type = 1
2026-12-29 10:03:05.182 BinaryEyeLife[97821:950643] D/SyncCaptureSessionImpl: [ul1@12c643c0] start openCaptureSession
2026-12-29 10:03:05.183 BinaryEyeLife[97821:950643] D/DeferrableSurface: use count+1, useCount=2 oj0@12d25310
2026-12-29 10:03:05.183 BinaryEyeLife[97821:950643] D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](oj0@12d0c1c0}
2026-12-29 10:03:05.183 BinaryEyeLife[97821:950643] D/DeferrableSurface: use count+1, useCount=1 oj0@12d0c1c0
2026-12-29 10:03:05.183 BinaryEyeLife[97821:950643] camera2: session with preview, reader 1920x1080 format 0x23
2026-12-29 10:03:05.184 BinaryEyeLife[97821:950643] D/SyncCaptureSessionImpl: [ul1@12c643c0] Session onConfigured()
2026-12-29 10:03:05.184 BinaryEyeLife[97821:950643] D/CaptureSession: Attempting to send capture request onConfigured
2026-12-29 10:03:05.184 BinaryEyeLife[97821:950643] D/CaptureSession: Issuing request for session.
2026-12-29 10:03:05.184 BinaryEyeLife[97821:950643] D/Camera2CaptureRequestBuilder: createCaptureRequest
2026-12-29 10:03:05.185 BinaryEyeLife[97821:950643] camera2: camera 0 streaming 1920x1080 to 1 preview(s)
2026-12-29 10:03:05.186 BinaryEyeLife[97821:950643] D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
2026-12-29 10:03:05.188 BinaryEyeLife[97821:950643] D/CaptureSession: CameraCaptureSession.onReady() OPENED
I/lx-jni: native first called: Java_de_markusfisch_android_zxingcpp_ZxingCpp_readYBuffer
2026-12-29 10:03:05.244 BinaryEyeLife[97821:950604] D/StreamStateObserver: Update Preview stream state to STREAMING
2026-12-29 10:03:05.270 BinaryEyeLife[97821:950240] av: surface showed 1 frames
objc[97821]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x113b60310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x113b94398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-29 10:03:05.492 BinaryEyeLife[97821:950240] perf: 19 frames, main thread stalls 10 over 16.7 ms, 3 over 50 ms, longest 196.2 ms, runtime work 178 us avg, 1076 us max | so far 1 s drawing, 10 stalls, 3 over 50 ms, longest 196.2 ms, work max 1076 us
2026-12-29 10:03:06.041 BinaryEyeLife[97821:950593] perf: warmed 56 view classes in 3 ms (background)
2026-12-29 10:03:06.636 BinaryEyeLife[97821:950240] ax: check ok, 1 views hold painted text, 2 elements
2026-12-29 10:03:08.191 BinaryEyeLife[97821:950510] perf: warmed fallback fonts in 455 ms (background), each ms: 13 9 1 4 3 2 0 3 4 4 1 0 1 0 1 1 0 0
2026-12-29 10:03:09.214 BinaryEyeLife[97821:950240] perf: text input warmed in 25 ms
2026-12-29 10:03:10.104 BinaryEyeLife[97821:950893] D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
2026-12-29 10:03:14.279 BinaryEyeLife[97821:950240] ax: first ask from accessibility, 2 elements
2026-12-29 10:03:15.168 BinaryEyeLife[97821:950240] av: surface showed 300 frames
2026-12-29 10:03:18.508 BinaryEyeLife[97821:950240] perf: startup at 15 s (ms after main): app delegate 112, didFinishLaunching 364, native libraries 384, droid start 590, Application made 590, providers 616, Application.onCreate 642, window 672, SplashActivity.onCreate 990, CameraActivity resumed 1176, CameraActivity.onCreate 1176, text input warmed 5711
## app's system log (last lines, full in sim-applog.log)
2026-12-29 10:03:05.181 Df BinaryEyeLife[97821:e8173] D/Camera2CaptureRequestBuilder: template type = 1
2026-12-29 10:03:05.182 Df BinaryEyeLife[97821:e8173] D/SyncCaptureSessionImpl: [ul1@12c643c0] start openCaptureSession
2026-12-29 10:03:05.183 Df BinaryEyeLife[97821:e8173] D/DeferrableSurface: use count+1, useCount=2 oj0@12d25310
2026-12-29 10:03:05.183 Df BinaryEyeLife[97821:e8173] D/DeferrableSurface: New surface in use[total_surfaces=3, used_surfaces=2](oj0@12d0c1c0}
2026-12-29 10:03:05.183 Df BinaryEyeLife[97821:e8173] D/DeferrableSurface: use count+1, useCount=1 oj0@12d0c1c0
2026-12-29 10:03:05.183 Df BinaryEyeLife[97821:e8173] camera2: session with preview, reader 1920x1080 format 0x23
2026-12-29 10:03:05.184 Df BinaryEyeLife[97821:e8173] D/SyncCaptureSessionImpl: [ul1@12c643c0] Session onConfigured()
2026-12-29 10:03:05.184 Df BinaryEyeLife[97821:e8173] D/CaptureSession: Attempting to send capture request onConfigured
2026-12-29 10:03:05.184 Df BinaryEyeLife[97821:e8173] D/CaptureSession: Issuing request for session.
2026-12-29 10:03:05.184 Df BinaryEyeLife[97821:e8173] D/Camera2CaptureRequestBuilder: createCaptureRequest
2026-12-29 10:03:05.184 Df BinaryEyeLife[97821:e8173] camera2: camera 0 streaming 1920x1080 to 1 preview(s)
2026-12-29 10:03:05.186 Df BinaryEyeLife[97821:e8173] D/CaptureSession: CameraCaptureSession.onConfigured() mState=OPENED
2026-12-29 10:03:05.188 Df BinaryEyeLife[97821:e8173] D/CaptureSession: CameraCaptureSession.onReady() OPENED
2026-12-29 10:03:05.241 Df BinaryEyeLife[97821:e814c] D/StreamStateObserver: Update Preview stream state to STREAMING
2026-12-29 10:03:05.270 Df BinaryEyeLife[97821:e7fe0] av: surface showed 1 frames
2026-12-29 10:03:05.492 Df BinaryEyeLife[97821:e7fe0] perf: 19 frames, main thread stalls 10 over 16.7 ms, 3 over 50 ms, longest 196.2 ms, runtime work 178 us avg, 1076 us max | so far 1 s drawing, 10 stalls, 3 over 50 ms, longest 196.2 ms, work max 1076 us
2026-12-29 10:03:05.899 Df BinaryEyeLife[97821:e7fe0] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x10e190900; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-29 10:03:06.041 Df BinaryEyeLife[97821:e8141] perf: warmed 56 view classes in 3 ms (background)
2026-12-29 10:03:06.636 Df BinaryEyeLife[97821:e7fe0] ax: check ok, 1 views hold painted text, 2 elements
2026-12-29 10:03:08.190 Df BinaryEyeLife[97821:e80ee] perf: warmed fallback fonts in 455 ms (background), each ms: 13 9 1 4 3 2 0 3 4 4 1 0 1 0 1 1 0 0
2026-12-29 10:03:09.213 Df BinaryEyeLife[97821:e7fe0] perf: text input warmed in 25 ms
2026-12-29 10:03:10.104 Df BinaryEyeLife[97821:e826d] D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
2026-12-29 10:03:14.279 Df BinaryEyeLife[97821:e7fe0] ax: first ask from accessibility, 2 elements
2026-12-29 10:03:15.167 Df BinaryEyeLife[97821:e7fe0] av: surface showed 300 frames
2026-12-29 10:03:18.508 Df BinaryEyeLife[97821:e7fe0] perf: startup at 15 s (ms after main): app delegate 112, didFinishLaunching 364, native libraries 384, droid start 590, Application made 590, providers 616, Application.onCreate 642, window 672, SplashActivity.onCreate 990, CameraActivity resumed 1176, CameraActivity.onCreate 1176, text input warmed 5711
## where the time went
+0s start
+0s simulator booted by prep.sh
+1s signed
+1s booted, home screen up
+2s installed
+4s launched
+28s watched 20s
+29s input tool ready
+160s steps done
+199s recording turned into GIF and contact sheet
+204s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+75s] Pillow ready
[+154s] frames.swift compiled
[+158s] fps.swift compiled
[+259s] simulator booted
[+259s] all ready
