# Android-lite: Mindustry

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 680 files in the APK, 0 under names that start with a dot
own APK kept for native code: 70M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6224 classes
ctorfix: 19 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 19 constructors put back in 19 classes
app classes: 6225 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 170
compat: 9 missing methods rewritten, 4 without helper, 13 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 98.8% (725 of 734 framework uses), 2 missing classes, 1 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- dalvik.system.DexClassLoader (6)
- dalvik.system.InMemoryDexClassLoader (2)

## Missing methods and fields in classes the runtime has (uses)
- android.content.Intent.resolveActivityInfo(Landroid/content/pm/PackageManager;I)Landroid/content/pm/ActivityInfo; (1)

## Missing uses by package
- dalvik.system: 8
- android.content: 1
verify: 0 of 55268 app methods have code the JVM cannot map
autostub: 3 classes generated (6 overrides inherited from the runtime), 1 members added, 0 filled in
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
- droid-crash: start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.anuke.mindustry density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher
	at lab.droid.Droid$10.run(Droid.java:164)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.ExceptionInInitializerError
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$10.run(Droid.java:163)
	... 5 more
Caused by: arc.util.ArcRuntimeException: Couldn't load shared library 'libarc64.so' for target: Linux, 64-bit
	at arc.util.SharedLibraryLoader.load(Unknown Source)
	at arc.util.ArcNativesLoader.load(Unknown Source)
	at arc.backend.android.AndroidApplication.<clinit>(Unknown Source)
	... 8 more
Caused by: arc.util.ArcRuntimeException: Unable to read file for extraction: libarc64.so
	at arc.util.SharedLibraryLoader.readFile(Unknown Source)
	at arc.util.SharedLibraryLoader.loadFile(Unknown Source)
	... 11 more

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher (3)
