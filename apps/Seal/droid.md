# Android-lite: Seal

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 6124 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 1057 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1057 constructors put back in 998 classes
app classes: 6274 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 83
compat: 7 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 111 files from the APK added to app.jar
coverage: 98.4% (32750 of 33297 framework uses), 43 missing classes, 308 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.system.Os (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.provider.DocumentsContract (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.security.NetworkSecurityPolicy (3)
- android.text.Annotation (3)
- android.view.ContentInfo (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.content.LocusId (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.media.ImageReader (2)
- android.media.MediaScannerConnection (2)
autostub: 82 classes generated (68 overrides inherited from the runtime), 286 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 10 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.junkfood.seal density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MMKV: Disable checkProcessMode()
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.tencent.mmkv.MMKV.initialize(Unknown Source)
	at com.junkfood.seal.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.junkfood.seal.MainActivity: java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at coil.size.Dimension.createViewModel(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$AndroidViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.SavedStateViewModelFactory.create(Unknown Source)
	at dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.DefaultLifecycleObserver$_CC.$default$create(Unknown Source)
	at dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.create(Unknown Source)
	at coil.ImageLoader$Builder.getViewModel$lifecycle_viewmodel_release(Unknown Source)
	at coil.disk.RealDiskCache$RealEditor.get(Unknown Source)
	at coil.util.DrawableUtils.get(Unknown Source)
	at coil.util.DrawableUtils.viewModel(Unknown Source)
	at com.junkfood.seal.MainActivity$onCreate$3.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.ui.platform.ComposeView.Content(Unknown Source)
	at com.junkfood.seal.MainActivity$onCreate$3.invoke(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.junkfood.seal.MainActivity: java.lang.reflect.InvocationTargetException (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
