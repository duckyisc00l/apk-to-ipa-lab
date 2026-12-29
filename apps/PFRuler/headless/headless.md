SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build)

## App errors (first line of each)
- droid-crash: start org.secuso.privacyfriendlyrulerapp.activities.RulerActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlyruler density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable @drawable/ic_menu_ruler = @drawable/ic_menu_ruler (not in the build)
droid-crash: start org.secuso.privacyfriendlyrulerapp.activities.RulerActivity: android.view.InflateException: Error inflating class com.google.android.material.navigation.NavigationView: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:82)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at org.secuso.privacyfriendlyrulerapp.activities.RulerActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: android.content.res.Resources$NotFoundException: Drawable @drawable/ic_menu_ruler
	at android.content.res.Resources.getDrawable(Resources.java:83)
	at android.content.Context.getDrawable(Context.java:56)
	at androidx.core.content.ContextCompat$Api21Impl.getDrawable(Unknown Source)
	at androidx.core.content.ContextCompat.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at androidx.appcompat.widget.ResourceManagerInternal.getDrawable(Unknown Source)
	at androidx.appcompat.content.res.AppCompatResources.getDrawable(Unknown Source)
	at androidx.appcompat.view.menu.MenuItemImpl.getIcon(Unknown Source)
	at com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.prepareMenuItems(Unknown Source)
	at com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter.update(Unknown Source)
	at com.google.android.material.internal.NavigationMenuPresenter.updateMenuView(Unknown Source)
	at com.google.android.material.navigation.NavigationView.inflateMenu(Unknown Source)
	at com.google.android.material.navigation.NavigationView.<init>(Unknown Source)
	at com.google.android.material.navigation.NavigationView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	... 17 more

```
