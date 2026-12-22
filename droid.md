# Android-lite: TropicalPuzzle

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 25 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 103 classes
ctorfix: 6 shared return tails copied onto their paths in 4 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 3 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 103 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 49
compat: 1 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.8% (1218 of 1220 framework uses), 0 missing classes, 2 missing members
sootcheck: 540 classes, 2830 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)

## Missing uses by package
- android.media: 2
verify: 0 of 2830 app methods have code the JVM cannot map
lx: translated and assembled on Linux (62M for both iPhone and Simulator)
autostub: 0 classes generated (0 overrides inherited from the runtime), 2 members added, 0 filled in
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
- droid-crash: start com.unity3d.player.UnityPlayerActivity: java.lang.UnsatisfiedLinkError: 'void com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator()'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 17 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bhalut.tropicalpuzzle density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Unable to find main
droid-crash: start com.unity3d.player.UnityPlayerActivity: java.lang.UnsatisfiedLinkError: 'void com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator()'
	at com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator(Native Method)
	at com.unity3d.player.UnityPlayer.resume(Unknown Source)
	at com.unity3d.player.UnityPlayerActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:105)
	at android.app.Activity.performCreate(Activity.java:89)
	at lab.droid.Droid$10.run(Droid.java:178)
	at lab.droid.Droid.guard(Droid.java:322)
	at lab.droid.Droid.create(Droid.java:162)
	at lab.droid.Droid$9.run(Droid.java:156)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.unity3d.player.UnityPlayerActivity: java.lang.UnsatisfiedLinkError: 'void com.unity3d.player.UnityPlayer.nativeRestartActivityIndicator()' (3)
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),x86 (3 files)
download sha1 85a3bfb966e3c8987b862a692afa14d0871d07fe, sha256 dae456f7c4591e7c95dd6a8cef683c0f3232f9cf43b58421e15ca8f4558cfb2c
signer Owner: ST=Antioquia, L=Medellin, O=Bhalut, CN=Abdel Mejia
signer SHA1: 79:26:CF:67:47:76:50:AF:30:B3:EC:B3:86:BC:FF:07:2C:49:32:FF
signer SHA256: B0:7C:8C:68:72:9C:40:30:43:8F:21:B2:B6:04:EF:FF:7B:71:14:AB:1E:B9:4D:CA:06:E9:DF:5E:A5:0B:9E:6E
