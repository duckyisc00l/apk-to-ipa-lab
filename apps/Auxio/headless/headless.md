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
- full relayout: 0.7 ms, 49 views measured
- one-view relayout: 0.20 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.oxycblt.auxio density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start org.oxycblt.auxio.MainActivity: android.view.InflateException: Error inflating class org.oxycblt.auxio.ui.AuxioToolbar: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButtonGroup: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.oxycblt.auxio.home.HomeFragment.onCreateBinding(Unknown Source)
	at org.oxycblt.auxio.ui.ViewBindingFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart$androidx$fragment$app$FragmentActivity(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButtonGroup: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.oxycblt.auxio.ui.AuxioToolbar.<init>(Unknown Source)
	at org.oxycblt.auxio.ui.AuxioToolbar.<init>(Unknown Source)
	at org.oxycblt.auxio.ui.AuxioToolbar.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 35 more
Caused by: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at okio.Path$$ExternalSyntheticBUOutline0.m$1(Unknown Source)
	at com.google.android.material.button.MaterialButton.getShapeAppearance(Unknown Source)
	at com.google.android.material.button.MaterialButtonGroup.addView(Unknown Source)
	at android.view.ViewGroup.addView(ViewGroup.java:75)
	at android.view.ViewGroup.addView(ViewGroup.java:71)
	at com.google.android.material.button.MaterialButtonGroup.<init>(Unknown Source)
	at com.google.android.material.button.MaterialButtonGroup.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 49 more

droid-crash: onPreDraw: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.oxycblt.auxio.ui.CoordinatorAppBarLayout.findScrollingChild(Unknown Source)
	at org.oxycblt.auxio.ui.CoordinatorAppBarLayout$$ExternalSyntheticLambda0.onPreDraw(Unknown Source)
	at android.view.ViewTreeObserver$2.run(ViewTreeObserver.java:49)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.ViewTreeObserver.dispatchOnPreDraw(ViewTreeObserver.java:49)
	at android.view.ViewTreeObserver.lab$afterLayout(ViewTreeObserver.java:56)
	at lab.droid.Droid.layoutNow0(Droid.java:261)
	at lab.droid.Droid.layoutNow(Droid.java:241)
	at lab.droid.Frames.frame(Frames.java:60)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: Handler: android.view.InflateException: Error inflating class com.google.android.material.button.MaterialButtonGroup: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.oxycblt.auxio.playback.PlaybackBarFragment.onCreateBinding(Unknown Source)
	at org.oxycblt.auxio.ui.ViewBindingFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.activityCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.Fragment$1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.IllegalStateException: Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.
	at okio.Path$$ExternalSyntheticBUOutline0.m$1(Unknown Source)
	at com.google.android.material.button.MaterialButton.getShapeAppearance(Unknown Source)
	at com.google.android.material.button.MaterialButtonGroup.addView(Unknown Source)
	at android.view.ViewGroup.addView(ViewGroup.java:75)
	at android.view.ViewGroup.addView(ViewGroup.java:71)
	at com.google.android.material.button.MaterialButtonGroup.<init>(Unknown Source)
	at com.google.android.material.button.MaterialButtonGroup.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 29 more

droid-crash: onPreDraw (again, x2): java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
droid-crash: onPreDraw (again, x3): java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
D/ProfileInstaller: Installing profile for org.oxycblt.auxio
```
