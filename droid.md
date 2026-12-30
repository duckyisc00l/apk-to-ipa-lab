# Android-lite: Merge2048

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 120 files in the APK, 11 under names that start with a dot (e.g. assets/.godot/exported/133200997/export-3ad5c15c4f3250da0cc7c1af1770d85f-main.scn)
  game data files: assets/.godot/exported/133200997/export-3ad5c15c4f3250da0cc7c1af1770d85f-main.scn, assets/scenes/main.tscn.remap, assets/scripts/app.gd.remap
own APK kept for native code: 3.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3883 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1902 shared return tails copied onto their paths in 1028 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 146 with too small a max stack, 68 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 34 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 3883 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 68
compat: 23 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 37 files from the APK added to app.jar
coverage: 98.6% (12758 of 12944 framework uses), 23 missing classes, 80 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4527 classes, 30738 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.view.FrameMetrics (9)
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
- android.telephony.SubscriptionManager (1)
- android.view.DragAndDropPermissions (1)
verify: 0 of 30738 app methods have code the JVM cannot map
lx: translated and assembled on Linux (160M for both iPhone and Simulator)
autostub: 33 classes generated (14 overrides inherited from the runtime), 81 members added, 0 filled in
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
droid: start com.mahiron.merge2048 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --edge_to_edge, --background_color, #121019]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=com.mahiron.merge2048/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --edge_to_edge, --background_color, #121019]
droid-crash: start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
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
	at android.app.Activity.performCreate(Activity.java:107)
	at lab.droid.Droid$13.run(Droid.java:354)
	at lab.droid.Droid.guard(Droid.java:513)
	at lab.droid.Droid.create(Droid.java:337)
	at lab.droid.Droid$12.run(Droid.java:295)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ProfileInstaller: Installing profile for com.mahiron.merge2048

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.godot.game.GodotApp: java.lang.UnsatisfiedLinkError: no godot_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files)
download sha1 d4aa116c9b7bb4e25f71564ec1e1d281b42dd23e, sha256 f1f285e84a3c002b2b4d272565b71e896cdd8e124aead6081cfa3261f3f7b5db
java library: 4 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 33 classes generated (14 overrides inherited from the runtime), 81 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: 2048 Merge 1.3.1 (11), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 32299 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: Vulkan on MoltenVK linked in
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated c++_shared godot_android hint_engine for MobiVM (5 archives per target)
    libc++_shared.so: code 1298 KB, data 90 KB, 4363 pointers, 2335 exports, ADRP re-aimed 1947, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgodot_android.so: code 67919 KB, data 3670 KB, 168838 pointers, 1022 exports, ADRP re-aimed 118287, canary loads 0, thread pointer stubs 40388, unwind table fixes 0
      note: lookup tables of distances into the writable data (switches that pick a pointer): 2 re-aimed
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 8
    libhint_engine.so: code 1046 KB, data 45 KB, 845 pointers, 1 exports, ADRP re-aimed 1520, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 487 bound (333 shim), 32 missing: ACameraCaptureSession_close ACameraCaptureSession_setRepeatingRequest ACameraCaptureSession_stopRepeating ACameraDevice_close ACameraDevice_createCaptureRequest ACameraDevice_createCaptureSession ACameraManager_create ACameraManager_delete ACameraManager_deleteCameraIdList ACameraManager_getCameraCharacteristics ACameraManager_getCameraIdList ACameraManager_openCamera ACameraMetadata_free ACameraMetadata_getConstEntry ACameraOutputTarget_create ACameraOutputTarget_free ACaptureRequest_addTarget ACaptureRequest_free ACaptureSessionOutputContainer_add ACaptureSessionOutputContainer_create ACaptureSessionOutputContainer_free ACaptureSessionOutput_create ACaptureSessionOutput_free AImageReader_acquireNextImage AImageReader_delete AImageReader_getWindow AImageReader_new AImageReader_setImageListener AImage_delete AImage_getPlaneData AImage_getPlanePixelStride AImage_getPlaneRowStride
    lx: arm64: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64/libMoltenVK.a
    lx: arm64: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB))
    lx: arm64-simulator: Vulkan from MoltenVK/MoltenVK/static/MoltenVK.xcframework/ios-arm64_x86_64-simulator/libMoltenVK.a
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB))
licences: notices for 4 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 3184 (no earlier build here)
Simulator build: exit 0 in 278 s
files whose names start with a dot: 11, 0 put back in Merge2048.app
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in Merge2048.app
classes unchanged since the last arm64 build: 0 of 3184 (no earlier build here)
