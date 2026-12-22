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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no mmkv in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.junkfood.seal.MainActivity: java.lang.RuntimeException: java.lang.reflect.InvocationTargetException
- droid-crash: layout: java.lang.reflect.InvocationTargetException
- droid-crash: layout (again, x2): java.lang.reflect.InvocationTargetException
- droid-crash: layout (again, x3): java.lang.reflect.InvocationTargetException

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 7 views measured
- one-view relayout: 0.43 ms, 7 views measured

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
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.junkfood.seal.MainActivity: java.lang.RuntimeException: java.lang.reflect.InvocationTargetException
	at lab.droid.Droid.rethrow(Droid.java:189)
	at lab.droid.Droid$11.run(Droid.java:212)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.reflect.InvocationTargetException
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
	at androidx.lifecycle.LifecycleRegistry.addObserver(Unknown Source)
	at androidx.compose.runtime.Latch$await$2$2.invoke(Unknown Source)
	at androidx.compose.ui.platform.AndroidComposeView.setOnViewTreeOwnersAvailable(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.setContent(Unknown Source)
	at androidx.compose.ui.platform.Wrapper_androidKt.setContent(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onAttachedToWindow(Unknown Source)
	at android.view.View.lab$attach(View.java:1003)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:169)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$addViewInner(ViewGroup.java:99)
	at android.view.ViewGroup.addView(ViewGroup.java:87)
	at lab.droid.Droid.show(Droid.java:253)
	at lab.droid.Droid$11.run(Droid.java:211)
	... 5 more
Caused by: java.lang.ExceptionInInitializerError
	at com.junkfood.seal.ui.page.settings.network.CookiesViewModel.<init>(Unknown Source)
	... 67 more
Caused by: coil.network.HttpException: lateinit property applicationScope has not been initialized
	at com.junkfood.seal.Hilt_App$1.getApplicationScope(Unknown Source)
	at com.junkfood.seal.util.DatabaseUtil.<clinit>(Unknown Source)
	... 68 more

droid-crash: layout: java.lang.reflect.InvocationTargetException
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
	at androidx.lifecycle.LifecycleRegistry.addObserver(Unknown Source)
	at androidx.compose.runtime.Latch$await$2$2.invoke(Unknown Source)
	at androidx.compose.ui.platform.AndroidComposeView.setOnViewTreeOwnersAvailable(Unknown Source)
	at androidx.compose.ui.platform.WrappedComposition.setContent(Unknown Source)
	at androidx.compose.ui.platform.Wrapper_androidKt.setContent(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onAttachedToWindow(Unknown Source)
	at android.view.View.lab$attach(View.java:1003)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:169)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:170)
	at android.view.ViewGroup.lab$addViewInner(ViewGroup.java:99)
	at android.view.ViewGroup.addView(ViewGroup.java:87)
	at lab.droid.Droid.show(Droid.java:253)
	at lab.droid.Droid$11.run(Droid.java:211)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError
	at com.junkfood.seal.ui.page.settings.network.CookiesViewModel.<init>(Unknown Source)
	... 67 more
Caused by: coil.network.HttpException: lateinit property applicationScope has not been initialized
	at com.junkfood.seal.Hilt_App$1.getApplicationScope(Unknown Source)
	at com.junkfood.seal.util.DatabaseUtil.<clinit>(Unknown Source)
	... 68 more

D/ProfileInstaller: Installing profile for com.junkfood.seal
droid-crash: layout (again, x2): java.lang.reflect.InvocationTargetException
droid-crash: layout (again, x3): java.lang.reflect.InvocationTargetException
```
