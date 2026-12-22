SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'HeliBoard Settings' -> nothing changed
- tap 'Languages & Layouts' -> nothing changed
- tap 'English (US)' -> nothing changed
- tap 'Preferences' -> nothing changed
- tap 'Appearance' -> nothing changed
- tap 'Toolbar' -> nothing changed
- tap 'Text correction' -> nothing changed
- tap 'Secondary layouts' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 13.6 ms, worst 15.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start helium314.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeviceProtectedUtils: Device encrypted storage is empty, copying values from credential encrypted storage
I/FoldableUtils: foldable
W/Settings: onSharedPreferenceChanged called before loadSettings.
I/startup: Starting helium314.keyboard version 4.2 (4201) on Android 14 (SDK 34)
I/InputAttributes: InputType.TYPE_NULL is specified
I/Settings: loadSettings
W/JniUtils: Could not load system glide typing library jni_latinimegoogle: no jni_latinimegoogle in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
W/JniUtils: Could not load native library jni_latinime
java.lang.UnsatisfiedLinkError: no jni_latinime in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at helium314.keyboard.latin.utils.JniUtils.<clinit>(Unknown Source)
	at helium314.keyboard.latin.settings.SettingsValues.<init>(Unknown Source)
	at helium314.keyboard.latin.settings.Settings.loadSettings(Unknown Source)
	at helium314.keyboard.settings.SettingsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

I/Settings: loadSettings
D/ProfileInstaller: Installing profile for helium314.keyboard
```
