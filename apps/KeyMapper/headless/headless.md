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
droid-missing: android.media.AudioManager.getActivePlaybackConfigurations()
droid-missing: android.media.AudioManager$AudioPlaybackCallback.<init>
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at ai.a(Unknown Source)
	at ai.g(Unknown Source)
	at wh.invoke(Unknown Source)
	at uf5.getValue(Unknown Source)
	at ai.f(Unknown Source)
	at ai.<init>(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at f20.b(Unknown Source)
	at f20.onCreate(Unknown Source)
	at io.github.sds100.keymapper.KeyMapperApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: system service android.bluetooth.BluetoothManager
droid-missing: system service android.hardware.input.InputManager
droid-crash: start io.github.sds100.keymapper.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at ai.a(Unknown Source)
	at ai.g(Unknown Source)
	at wh.invoke(Unknown Source)
	at uf5.getValue(Unknown Source)
	at ai.f(Unknown Source)
	at ai.<init>(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at d81.get(Unknown Source)
	at oi1.get(Unknown Source)
	at oq.a(Unknown Source)
	at tl0.onCreate(Unknown Source)
	at androidx.fragment.app.p.onCreate(Unknown Source)
	at l20.onCreate(Unknown Source)
	at sg2.onCreate(Unknown Source)
	at io.github.sds100.keymapper.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.media.AudioManager.unregisterAudioPlaybackCallback()
D/ProfileInstaller: Installing profile for io.github.sds100.keymapper
```
