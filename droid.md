# Android-lite: AntimineL

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4181 classes
libGDX natives: libgdx.so (iOS libraries 1.12.1 linked in the iPhone build)
ctorfix: 3 interface-method calls fixed in 2 classes
ctorfix: 1332 shared return tails copied onto their paths in 713 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 116 new arrays given a slot of their own
ctorfix: 292 constructors put back in 283 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 4181 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 16
compat: 16 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (48359 of 48478 framework uses), 17 missing classes, 78 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4618 classes, 28497 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.app.SharedElementCallback (3)
- android.os.DropBoxManager$Entry (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.os.DropBoxManager (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.transition.PatternPathMotion (1)
- android.view.RoundedCorner (1)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (1)
- android.view.inspector.PropertyMapper (1)
- android.view.inspector.PropertyReader (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
verify: 0 of 28497 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.6M for both iPhone and Simulator)
autostub: 27 classes generated (26 overrides inherited from the runtime), 76 members added, 0 filled in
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
- full relayout: 0.3 ms, 35 views measured
- one-view relayout: 0.11 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/a: ACRA is enabled for dev.lucanlm.antimine, initializing...
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (2 files),armeabi-v7a (2 files),x86 (2 files),x86_64 (2 files)
download sha1 898ff283f196571c89c2c2183c2bdea494e142f1, sha256 e7b635b6629bc5b0f59c2700a82079386a90f3a04b39e92e0cf0bb090979e974
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: C4:05:2E:CB:C2:23:15:74:9E:25:61:D0:65:45:1D:84:01:ED:8D:34
signer SHA256: 5B:7E:14:17:BF:2B:BE:A6:80:64:A0:A1:8D:F6:04:D4:71:2F:D6:BE:04:8C:E6:6A:6F:78:97:37:6F:C1:69:9E
java library: 4 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 27 classes generated (26 overrides inherited from the runtime), 76 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Antimine 17.6.3 F (1706031), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 29734 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated gdx sgtatham for MobiVM (3 archives per target)
    libgdx.so: code 157 KB, data 6 KB, 52 pointers, 116 exports, ADRP re-aimed 157, canary loads 0, thread pointer stubs 40, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 3
    libsgtatham.so: code 312 KB, data 21 KB, 1657 pointers, 589 exports, ADRP re-aimed 600, canary loads 0, thread pointer stubs 91, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
    imports: 69 bound (32 shim), 0 missing
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
libGDX: its native code is the app's own, translated (libGDX's iOS libraries not needed)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2733 (no earlier build here)
Simulator build: exit 0 in 170 s
classes unchanged since the last arm64 build: 0 of 2733 (no earlier build here)
