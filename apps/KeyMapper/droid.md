# Android-lite: KeyMapper

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 10532 classes
ctorfix: 85 interface-method calls fixed in 45 classes
ctorfix: 3 super calls on indirect superinterfaces routed through a direct one in 1 classes
ctorfix: 1587 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 401 with too small a max stack
ctorfix: 1591 constructors put back in 1553 classes
app classes: 10682 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 361
compat: 20 missing methods rewritten, 15 without helper, 23 classes absent from the rt
java resources: 151 files from the APK added to app.jar
coverage: 97.9% (61411 of 62722 framework uses), 118 missing classes, 308 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityService (66)
- android.service.quicksettings.TileService (39)
- android.transition.Transition (39)
- android.accessibilityservice.GestureDescription$Builder (37)
- android.service.quicksettings.Tile (34)
- android.app.SearchableInfo (31)
- android.accessibilityservice.GestureDescription$StrokeDescription (27)
- android.transition.TransitionSet (18)
- android.view.textclassifier.TextClassification (17)
- android.accessibilityservice.AccessibilityServiceInfo (16)
- android.transition.TransitionValues (16)
- android.inputmethodservice.InputMethodService (15)
- android.net.nsd.NsdServiceInfo (14)
- android.app.ActivityOptions (13)
- android.hardware.camera2.CameraCharacteristics (12)
- android.hardware.camera2.CameraManager (12)
- android.provider.DocumentsContract (12)
- android.system.Os (12)
- android.view.inputmethod.InputMethodInfo (12)
- android.accessibilityservice.AccessibilityService$SoftKeyboardController (10)
- android.content.AttributionSource$Builder (10)
- android.widget.Magnifier (10)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 155 classes generated (140 overrides inherited from the runtime), 305 members added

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
- android.media.AudioManager.getActivePlaybackConfigurations()
- android.media.AudioManager$AudioPlaybackCallback.<init>
- system service android.bluetooth.BluetoothManager
- system service android.hardware.input.InputManager
- android.media.AudioManager.unregisterAudioPlaybackCallback()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.sds100.keymapper density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at ak5.<clinit>(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "ak5.b" is null
	at ak5.a(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/f20: KeyMapperApp: OnCreate
I/f20: KeyMapperApp: Init

## Not covered yet: Android parts the app called while running (calls)
- system service android.hardware.input.InputManager (2)
- system service android.bluetooth.BluetoothManager (2)
- android.media.AudioManager.getActivePlaybackConfigurations() (2)
- android.media.AudioManager$AudioPlaybackCallback.<init> (2)
- android.media.AudioManager.unregisterAudioPlaybackCallback() (1)

## Errors the runtime caught (the app kept going)
- start io.github.sds100.keymapper.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
- provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "ak5.b" is null (2)
- Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (2)
