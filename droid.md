# Android-lite: BouncingOrb

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 31 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4702 classes
ctorfix: 17 interface-method calls fixed in 15 classes
ctorfix: 664 shared return tails copied onto their paths in 503 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 162 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 4702 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 88
compat: 17 missing methods rewritten, 7 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.2% (33779 of 34049 framework uses), 28 missing classes, 130 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5346 classes, 38197 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.content.pm.PermissionInfo (4)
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
- android.media.MediaDrm (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 38197 app methods have code the JVM cannot map
lx: translated and assembled on Linux (127M for both iPhone and Simulator)
autostub: 46 classes generated (21 overrides inherited from the runtime), 128 members added, 0 filled in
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
droid: start com.maheshwaran.bouncingorb density 3.0 screen 1170x2289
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
download sha1 616f10e89c7b0ada18628262b436c843e57fc510, sha256 13a6631f200a4ff16274e3f8d458987df0d9f1ece2cbfc4a7a64b3fb569ac71d
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 46 classes generated (21 overrides inherited from the runtime), 128 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Bouncing Orb 1.0.1 (2), orientation landscape
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 40273 methods, under 60000: every class is kept
case fix: 44 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated _burst_generated c++_shared game il2cpp main swappywrapper unity for MobiVM (8 archives per target)
    lib_burst_generated.so: code 121 KB, data 19 KB, 156 pointers, 195 exports, ADRP re-aimed 535, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgame.so: code 141 KB, data 27 KB, 532 pointers, 293 exports, ADRP re-aimed 593, canary loads 0, thread pointer stubs 67, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 31955 KB, data 4758 KB, 237765 pointers, 2412 exports, ADRP re-aimed 187778, canary loads 0, thread pointer stubs 3670, unwind table fixes 3477
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 203 KB, data 35 KB, 700 pointers, 497 exports, ADRP re-aimed 1300, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 18401 KB, data 1570 KB, 31407 pointers, 7 exports, ADRP re-aimed 38142, canary loads 0, thread pointer stubs 2757, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5291 instructions moved to stubs that keep it per thread
    imports: 411 bound (251 shim), 3 missing: __system_property_read gethostbyaddr process_vm_readv
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2722 of 2722
Simulator build: exit 0 in 15 s
classes unchanged since the last arm64 build: 2722 of 2722
