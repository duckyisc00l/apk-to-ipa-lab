# Android-lite: Charades

android.jar: /tmp/android-34.jar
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
autostub: 3 classes generated (0 overrides inherited from the runtime), 8 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1091 in SurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.01 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.feliarroyo.charades density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/GameSDKManager: gamesdk system service is not available
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: full screen on
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
audio: pcm peak 0.4 after 300 writes
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
