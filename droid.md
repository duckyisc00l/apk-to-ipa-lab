# Android-lite: UnityHorsePoker

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 16 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4730 classes
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 671 shared return tails copied onto their paths in 508 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 122 new arrays given a slot of their own
ctorfix: 4 constructors put back in 4 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 4724 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 94
compat: 15 missing methods rewritten, 7 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.2% (34298 of 34568 framework uses), 27 missing classes, 135 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5368 classes, 38702 methods read, 0 MobiVM can't read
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
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.media.MediaDrm (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
- android.text.method.MetaKeyKeyListener (1)
verify: 0 of 38702 app methods have code the JVM cannot map
lx: translated and assembled on Linux (54M for both iPhone and Simulator)
autostub: 48 classes generated (23 overrides inherited from the runtime), 133 members added, 0 filled in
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
droid: start com.vagabond.cardhigherlower density 3.0 screen 1170x2289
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
native code folders in the APK: arm64-v8a (6 files)
download sha1 190cd61f7ea9bca4693bfd6a600fb4167047ac5e, sha256 4bd03eabb8ced9da2ccfce27486b77e8e06b5b404ec13ee3634f5ada1a895b19
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: 01:01:13:F9:2A:F5:C2:85:5A:99:11:DB:32:1A:DC:B6:7E:8B:AA:3C
signer SHA256: 11:5E:C8:22:AA:41:A9:E1:E0:64:90:D4:9B:15:A4:D1:21:5F:44:E9:BA:76:6F:44:AC:11:4A:E7:03:00:2C:67
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 48 classes generated (23 overrides inherited from the runtime), 133 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Unity HORSE 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 40771 methods, under 60000: every class is kept
case fix: 74 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated c++_shared game il2cpp main swappywrapper unity for MobiVM (7 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libgame.so: code 141 KB, data 27 KB, 530 pointers, 292 exports, ADRP re-aimed 597, canary loads 0, thread pointer stubs 67, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 8196 KB, data 2813 KB, 54416 pointers, 2408 exports, ADRP re-aimed 51141, canary loads 0, thread pointer stubs 656, unwind table fixes 596
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 201 KB, data 32 KB, 680 pointers, 479 exports, ADRP re-aimed 1136, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 10671 KB, data 1268 KB, 19086 pointers, 7 exports, ADRP re-aimed 30794, canary loads 0, thread pointer stubs 1572, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 1965 instructions moved to stubs that keep it per thread
    imports: 399 bound (248 shim), 2 missing: __system_property_read process_vm_readv
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2724 of 2724
Simulator build: exit 0 in 18 s
classes unchanged since the last arm64 build: 0 of 2724 (no earlier build here)
