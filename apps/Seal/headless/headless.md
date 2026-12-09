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
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.AnchoredGroupPath.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.CompositionLocalsKt.ProvideCommonCompositionLocals(Unknown Source)
	at androidx.compose.material3.TooltipKt$TooltipBox$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.AnchoredGroupPath.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.AnchoredGroupPath.CompositionLocalProvider(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition$setContent$1$1.invoke(Unknown Source)
	at androidx.compose.runtime.internal.ComposableLambdaImpl.invoke(Unknown Source)
	at androidx.compose.runtime.AnchoredGroupPath.invokeComposable(Unknown Source)
	at androidx.compose.runtime.ComposerImpl.doCompose(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.composeContent(Unknown Source)
	at androidx.compose.runtime.Recomposer.composeInitial$runtime_release(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.composeInitial(Unknown Source)
	at androidx.compose.runtime.CompositionImpl.setContent(Unknown Source)
	at androidx.compose.runtime.Latch$await$2$2.invoke(Unknown Source)
	at androidx.compose.ui.platform.AndroidComposeView.setOnViewTreeOwnersAvailable(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.setContent(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.onStateChanged(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry$ObserverWithState.dispatchEvent(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.sync(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.moveToState(Unknown Source)
	at androidx.lifecycle.LifecycleRegistry.handleLifecycleEvent(Unknown Source)
	at androidx.lifecycle.Lifecycle.dispatch$lifecycle_runtime_release(Unknown Source)
	at androidx.lifecycle.ReportFragment$LifecycleCallbacks.onActivityPostCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:83)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError
	at com.junkfood.seal.ui.page.settings.network.CookiesViewModel.<init>(Unknown Source)
	... 55 more
Caused by: coil.network.HttpException: lateinit property applicationScope has not been initialized
	at com.junkfood.seal.Hilt_App$1.getApplicationScope(Unknown Source)
	at com.junkfood.seal.util.DatabaseUtil.<clinit>(Unknown Source)
	... 56 more

D/ProfileInstaller: Installing profile for com.junkfood.seal
```
