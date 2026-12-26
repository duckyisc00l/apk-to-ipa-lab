# Android-lite: Charades

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 28 files in the APK, 0 under names that start with a dot
own APK kept for native code: 13M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 199 classes
ctorfix: 34 shared return tails copied onto their paths in 20 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 16 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 198 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 50
compat: 2 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.7% (3121 of 3131 framework uses), 2 missing classes, 7 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 635 classes, 3249 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.pm.ResolveInfo$DisplayNameComparator (1)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.Context.checkCallingOrSelfUriPermission(Landroid/net/Uri;I)I (2)
- android.app.Fragment.shouldShowRequestPermissionRationale(Ljava/lang/String;)Z (1)
- android.content.Intent.createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;Landroid/content/IntentSender;)Landroid/content/Intent; (1)
- android.content.pm.PackageInfo.providers:[Landroid/content/pm/ProviderInfo; (1)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.widget.EditText.onSelectionChanged(II)V (1)

## Missing uses by package
- android.content: 3
- android.content.pm: 2
- android.media: 2
- android.app: 1
- android.view: 1
- android.widget: 1
verify: 0 of 3249 app methods have code the JVM cannot map
lx: translated and assembled on Linux (134M for both iPhone and Simulator)
autostub: 3 classes generated (0 overrides inherited from the runtime), 8 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.08 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.feliarroyo.charades density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/GameSDKManager: gamesdk system service is not available
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (8 files),armeabi-v7a (8 files)
download sha1 377c191394290faf7f4dab5d99c8c3f6a2915245, sha256 5895087c68d5946618b8da1de3f702b46ab2d1c923430581d220340c6f24519f
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: 24:31:19:12:87:20:17:4A:49:C6:44:AF:EA:86:BE:D3:6C:10:86:44
signer SHA256: 2D:3F:FA:59:EB:7B:D0:29:BF:79:81:87:96:11:1E:69:80:36:57:2C:28:33:96:62:6A:3E:69:29:26:EB:D4:A4
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 3 classes generated (0 overrides inherited from the runtime), 8 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Charadas 2026.12.02 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3690 methods, under 60000: every class is kept
case fix: 42 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated AdaptivePerformanceAndroid AdaptivePerformanceHint AdaptivePerformanceThermalHeadroom AndroidCpuUsage _burst_generated il2cpp main unity for MobiVM (9 archives per target)
    libAdaptivePerformanceAndroid.so: code 7 KB, data 8 KB, 14 pointers, 12 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libAdaptivePerformanceHint.so: code 11 KB, data 8 KB, 30 pointers, 18 exports, ADRP re-aimed 74, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    libAdaptivePerformanceThermalHeadroom.so: code 6 KB, data 6 KB, 9 pointers, 3 exports, ADRP re-aimed 13, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libAndroidCpuUsage.so: code 2 KB, data 4 KB, 8 pointers, 11 exports, ADRP re-aimed 18, canary loads 0, thread pointer stubs 2, unwind table fixes 0
    lib_burst_generated.so: code 101 KB, data 6 KB, 82 pointers, 104 exports, ADRP re-aimed 261, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libil2cpp.so: code 38559 KB, data 5232 KB, 264276 pointers, 2359 exports, ADRP re-aimed 285412, canary loads 0, thread pointer stubs 1148, unwind table fixes 4490
    libmain.so: code 3 KB, data 4 KB, 20 pointers, 8 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libunity.so: code 16625 KB, data 1302 KB, 28053 pointers, 6 exports, ADRP re-aimed 33328, canary loads 0, thread pointer stubs 2460, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5038 instructions moved to stubs that keep it per thread
    imports: 412 bound (239 shim), 8 missing: AThermal_acquireManager AThermal_getCurrentThermalStatus AThermal_getThermalHeadroom AThermal_registerThermalStatusListener AThermal_releaseManager AThermal_unregisterThermalStatusListener __system_property_read gethostbyaddr
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2682 of 2696
Simulator build: exit 0 in 26 s
classes unchanged since the last arm64 build: 2682 of 2696
