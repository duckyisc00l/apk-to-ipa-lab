# Android-lite: Bulwark

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 237 files in the APK, 60 under names that start with a dot (e.g. assets/.godot/imported/battle.ogg-576bf3ec901858044b48cc31e9617e45.oggvorbisstr)
  game data files: assets/.godot/exported/133200997/export-ee3a0a5dd0b19ae67d226988a1a78394-achievements_screen.scn, assets/.godot/exported/133200997/export-027fdc25cc10591bbf2918ec8428eb49-credits_screen.scn, assets/.godot/exported/133200997/export-c2a7af834e91ff64325daddf58e45dc0-game.scn
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3882 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1906 shared return tails copied onto their paths in 1030 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 146 with too small a max stack, 62 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3882 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 68
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 10 files from the APK added to app.jar
coverage: 98.4% (12981 of 13195 framework uses), 25 missing classes, 89 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4526 classes, 30742 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.content.pm.PermissionInfo (8)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.view.SurfaceControlViewHost (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.opengl.GLDebugHelper (1)
- android.opengl.GLException (1)
- android.os.NetworkOnMainThreadException (1)
verify: 0 of 30742 app methods have code the JVM cannot map
lx: translated and assembled on Linux (158M for both iPhone and Simulator)
autostub: 36 classes generated (18 overrides inherited from the runtime), 90 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.bulwark.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=org.bulwark.game/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at org.godotengine.godot.GodotLib.<clinit>(Unknown Source)
	at org.godotengine.godot.Godot.initEngine(Unknown Source)
	at org.godotengine.godot.GodotFragment.performEngineInitialization(Unknown Source)
	at org.godotengine.godot.GodotFragment.onCreate(Unknown Source)
	at androidx.fragment.app.Fragment.performCreate(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.create(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execSingleAction(Unknown Source)
	at androidx.fragment.app.BackStackRecord.commitNowAllowingStateLoss(Unknown Source)
	at org.godotengine.godot.GodotActivity.onCreate(Unknown Source)
	at com.godot.game.GodotApp.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

D/ProfileInstaller: Installing profile for org.bulwark.game
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 158004c8370e5f476f72e1c537aa08712c2e3b48, sha256 6832d7df954d6e878450b0749a8202e557de2269d1e4a74fa7c12924c9f3b8a9
signer Owner: CN=Bulwark, OU=Game, O=Bulwark, L=Unknown, ST=Unknown, C=RU
signer SHA1: A2:40:C8:D3:EB:01:66:F4:4D:B2:2A:AD:F8:CF:68:0D:4B:5B:54:89
signer SHA256: FA:C7:3C:49:58:0C:D8:1B:E7:DE:96:02:11:24:28:FF:CE:E5:9E:E5:0C:A4:20:44:F9:4C:6A:76:69:39:44:AA
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 36 classes generated (18 overrides inherited from the runtime), 90 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Bulwark 1.2.0 (9), orientation landscape
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 32303 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: Vulkan on MoltenVK linked in
lx: translated c++_shared godot_android for MobiVM (4 archives per target)
    libc++_shared.so: code 1298 KB, data 90 KB, 4363 pointers, 2335 exports, ADRP re-aimed 1947, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgodot_android.so: code 67919 KB, data 3670 KB, 168838 pointers, 1022 exports, ADRP re-aimed 118287, canary loads 0, thread pointer stubs 40388, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 8
    imports: 483 bound (330 shim), 32 missing: ACameraCaptureSession_close ACameraCaptureSession_setRepeatingRequest ACameraCaptureSession_stopRepeating ACameraDevice_close ACameraDevice_createCaptureRequest ACameraDevice_createCaptureSession ACameraManager_create ACameraManager_delete ACameraManager_deleteCameraIdList ACameraManager_getCameraCharacteristics ACameraManager_getCameraIdList ACameraManager_openCamera ACameraMetadata_free ACameraMetadata_getConstEntry ACameraOutputTarget_create ACameraOutputTarget_free ACaptureRequest_addTarget ACaptureRequest_free ACaptureSessionOutputContainer_add ACaptureSessionOutputContainer_create ACaptureSessionOutputContainer_free ACaptureSessionOutput_create ACaptureSessionOutput_free AImageReader_acquireNextImage AImageReader_delete AImageReader_getWindow AImageReader_new AImageReader_setImageListener AImage_delete AImage_getPlaneData AImage_getPlanePixelStride AImage_getPlaneRowStride
    lx: arm64: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64/libMoltenVK.a
    lx: arm64-simulator: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64_x86_64-simulator/libMoltenVK.a
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2729 (no earlier build here)
Simulator build: exit 0 in 271 s
files whose names start with a dot: 60, 0 put back in Bulwark.app
classes unchanged since the last arm64 build: 0 of 2729 (no earlier build here)
