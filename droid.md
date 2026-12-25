# Android-lite: PendulumT

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4733 classes
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2185 shared return tails copied onto their paths in 1184 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 119 new arrays given a slot of their own
ctorfix: 4 constructors put back in 4 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 4727 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 93
compat: 15 missing methods rewritten, 7 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.2% (34238 of 34506 framework uses), 25 missing classes, 136 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5371 classes, 38796 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.graphics.RegionIterator (5)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.DragAndDropPermissions (1)
- android.view.PixelCopy (1)
verify: 0 of 38796 app methods have code the JVM cannot map
lx: translated and assembled on Linux (157M for both iPhone and Simulator)
autostub: 46 classes generated (21 overrides inherited from the runtime), 134 members added, 0 filled in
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
- droid-crash: start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Avt0r.Pendulum density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity
	at lab.droid.Droid$11.run(Droid.java:213)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: no game in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at com.unity3d.player.UnityPlayerGameActivity.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$11.run(Droid.java:212)
	... 5 more

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.unity3d.player.UnityPlayerGameActivity: java.lang.RuntimeException: can't create activity com.unity3d.player.UnityPlayerGameActivity (3)
native code folders in the APK: arm64-v8a (7 files)
download sha1 2befa5facb6cf940c306085c569861c97c4fe28f, sha256 62a902ac504a6e500d641d5d96a8f9972c98f861820dd17bac3c518fa305263e
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: B2:8A:00:45:02:DE:24:5B:82:51:06:3A:DC:8B:2F:2D:68:9D:32:80
signer SHA256: 45:10:50:C5:AD:96:31:6B:03:34:CC:B5:A3:B4:EB:B8:E0:9E:96:8D:69:99:9F:F0:1C:BF:F1:B7:3A:98:30:55
abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks
type limit: already in MobiVM's compiler
line fix: line numbers read as MobiVM's Linux library writes them
autostub: 46 classes generated (21 overrides inherited from the runtime), 134 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Pendulum 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 40863 methods, under 60000: every class is kept
case fix: 65 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated _burst_generated c++_shared game il2cpp main swappywrapper unity for MobiVM (8 archives per target)
    lib_burst_generated.so: code 296 KB, data 41 KB, 327 pointers, 422 exports, ADRP re-aimed 4864, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libc++_shared.so: code 953 KB, data 70 KB, 3873 pointers, 2276 exports, ADRP re-aimed 2629, canary loads 0, thread pointer stubs 430, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgame.so: code 142 KB, data 17 KB, 701 pointers, 303 exports, ADRP re-aimed 647, canary loads 0, thread pointer stubs 61, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 44944 KB, data 5597 KB, 315664 pointers, 2349 exports, ADRP re-aimed 254602, canary loads 0, thread pointer stubs 3325, unwind table fixes 2322
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 7 KB, data 8 KB, 20 pointers, 1 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 202 KB, data 22 KB, 680 pointers, 479 exports, ADRP re-aimed 1187, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 19042 KB, data 1366 KB, 32485 pointers, 7 exports, ADRP re-aimed 40587, canary loads 0, thread pointer stubs 2698, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5102 instructions moved to stubs that keep it per thread
    imports: 412 bound (241 shim), 2 missing: __system_property_read gethostbyaddr
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2725 (no earlier build here)
Simulator build: exit 0 in 187 s
classes unchanged since the last arm64 build: 0 of 2725 (no earlier build here)
