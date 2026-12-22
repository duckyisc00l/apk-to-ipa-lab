# Android-lite: Shizuku

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.5M
dex2jar: 1 dex files -> 1770 classes
ctorfix: 335 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 296 shared return tails copied onto their paths in 175 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 119 with too small a max stack, 89 new arrays given a slot of their own
ctorfix: 336 constructors put back in 294 classes
app classes: 1844 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 13
compat: 14 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.8% (28780 of 28851 framework uses), 10 missing classes, 42 missing members
type limit: already in MobiVM's compiler
sootcheck: 2281 classes, 11580 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.RegionIterator (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.os.ParcelFileDescriptor.createPipe()[Landroid/os/ParcelFileDescriptor; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.os.IBinder.dump(Ljava/io/FileDescriptor;[Ljava/lang/String;)V (2)
- android.os.IBinder.dumpAsync(Ljava/io/FileDescriptor;[Ljava/lang/String;)V (2)
- android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 11580 app methods have code the JVM cannot map
lx: translated and assembled on Linux (664K for both iPhone and Simulator)
autostub: 16 classes generated (29 overrides inherited from the runtime), 40 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application moe.shizuku.manager.ShizukuApplication: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
- droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start moe.shizuku.privileged.api density 3.0 screen 1170x2289
droid-crash: Application moe.shizuku.manager.ShizukuApplication: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at rikka.shizuku.se.a(Unknown Source)
	at moe.shizuku.manager.ShizukuApplication.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$2.run(Droid.java:102)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:99)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ClassNotFoundException: dalvik.system.VMRuntime
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 9 more

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null
	at rikka.shizuku.Hn.f(Unknown Source)
	at rikka.shizuku.b2.r(Unknown Source)
	at rikka.shizuku.b2.onCreate(Unknown Source)
	at rikka.shizuku.d2.onCreate(Unknown Source)
	at moe.shizuku.manager.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (3)
- Application moe.shizuku.manager.ShizukuApplication: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime (3)
