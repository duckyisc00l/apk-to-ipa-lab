# Android-lite: KOReader

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 719 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 719 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 3
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 3 files from the APK added to app.jar
coverage: 97.8% (12773 of 13059 framework uses), 16 missing classes, 132 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.app.NativeActivity (12)
- android.app.AppComponentFactory (6)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.system.Os (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputConnectionWrapper (4)
- android.app.AppOpsManager (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.system.OsConstants (1)
- android.system.StructStat (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.text.TextUtils.writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V (9)
- android.view.KeyEvent.normalizeMetaState(I)I (8)
- android.text.TextUtils.CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator; (6)
- android.view.View.getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState; (6)
autostub: 21 classes generated (21 overrides inherited from the runtime), 118 members added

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
- android.app.NativeActivity.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.koreader.launcher.fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.app.NativeActivity.<init>
I/MainActivity: loading libluajit-launcher
droid-crash: start org.koreader.launcher.MainActivity: java.lang.RuntimeException: can't create activity org.koreader.launcher.MainActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.UnsatisfiedLinkError: no luajit-launcher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.koreader.launcher.MainActivity.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more

```

## Not covered yet: Android parts the app called while running (calls)
- android.app.NativeActivity.<init> (2)

## Errors the runtime caught (the app kept going)
- start org.koreader.launcher.MainActivity: java.lang.RuntimeException: can't create activity org.koreader.launcher.MainActivity (2)
