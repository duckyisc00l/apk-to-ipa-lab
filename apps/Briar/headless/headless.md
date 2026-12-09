SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.transition.Transition.<init>
- android.transition.Visibility.<init>
- android.transition.Fade.<init>
- android.view.Window.setExitTransition()
- android.view.View.getFilterTouchesWhenObscured()
- android.bluetooth.BluetoothAdapter.getDefaultAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 70 views measured
- one-view relayout: 0.85 ms, 31 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.briarproject.briar.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.transition.Transition.<init>
droid-missing: android.transition.Visibility.<init>
droid-missing: android.transition.Fade.<init>
droid-missing: android.view.Window.setExitTransition()
droid-missing: android.view.View.getFilterTouchesWhenObscured()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.bluetooth.BluetoothAdapter.getDefaultAdapter()
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start org.briarproject.briar.android.navdrawer.NavDrawerActivity: android.view.InflateException: Error inflating class io.github.kobakei.materialfabspeeddial.FabSpeedDial: java.lang.RuntimeException: Not implemented
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at org.briarproject.briar.android.contact.ContactListFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentStore.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentController.dispatchActivityCreated(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at org.briarproject.briar.android.activity.BaseActivity.onStart(Unknown Source)
	at org.briarproject.briar.android.activity.BriarActivity.onStart(Unknown Source)
	at org.briarproject.briar.android.navdrawer.NavDrawerActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at org.briarproject.briar.android.splash.SplashScreenActivity.startNextActivity(Unknown Source)
	at org.briarproject.briar.android.splash.SplashScreenActivity.lambda$onCreate$0(Unknown Source)
	at org.briarproject.briar.android.splash.SplashScreenActivity.$r8$lambda$D7OUbvpPARh7QUcp2iDRVz98tvw(Unknown Source)
	at org.briarproject.briar.android.splash.SplashScreenActivity$$ExternalSyntheticLambda0.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:32)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.RuntimeException: Not implemented
	at io.github.kobakei.materialfabspeeddial.FabSpeedDialMenuItem.setShowAsAction(Unknown Source)
	at android.view.MenuInflater.fill(MenuInflater.java:37)
	at android.view.MenuInflater.inflate(MenuInflater.java:16)
	at io.github.kobakei.materialfabspeeddial.FabSpeedDial.initLayout(Unknown Source)
	at io.github.kobakei.materialfabspeeddial.FabSpeedDial.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 34 more

D/ProfileInstaller: Installing profile for org.briarproject.briar.android
```
