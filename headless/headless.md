SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 60000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 15% 75%` -> ok
- `wait 2000` -> ok
- `shot 1-walked` -> saved 1-walked.png
- `tapxy 85% 60%` -> ok
- `wait 2000` -> ok
- `shot 2-looked` -> saved 2-looked.png
- `two 15% 75% 85% 60% 3000` -> ok
- `shot 3-walk-and-look` -> saved 3-walk-and-look.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 15 in SurfaceView 1408x720, 64 or more colours on screen

## Missing Android features hit
- android.net.LocalServerSocket.<init>
- android.net.LocalServerSocket.accept()
- android.net.LocalServerSocket.close()
- android.view.WindowInsets.getRoundedCorner()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.jirattemple.walk density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Blocked Status changed, Blocked: false
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@68e5eea7
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] Found ProjectName = JiratTemple
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Shipping
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
headless: GL context ES 2
V/UE: [NetworkChangedManager] Connectivity hasn't changed. Current state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Full network check complete. State: CONNECTION_AVAILABLE
headless: GL surface released after 0 frames
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../JiratTemple/JiratTemple.uproject"
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.CHANGE_WIFI_MULTICAST_STATE has granted
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreateBody(), activityContext = com.epicgames.unreal.GameActivity@68e5eea7
D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png
D/UE: [GameActivity] Target SDK is 36.  This may cause issues if permissions are denied by the user.
droid-missing: android.net.LocalServerSocket.<init>
droid-missing: android.net.LocalServerSocket.accept()
droid-missing: android.net.LocalServerSocket.close()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid-missing: android.view.WindowInsets.getRoundedCorner()
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly
droid: SurfaceView surface held 2000 ms for the app's threads
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
D/ProfileInstaller: Installing profile for com.jirattemple.walk
```
