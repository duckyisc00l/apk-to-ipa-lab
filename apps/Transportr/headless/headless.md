SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Choose Area' -> nothing changed
- tap 'Asia' -> the screen changed
- tap '🇦🇪' -> the screen changed
- tap 'United Arab Emirates' -> the screen changed
- tap 'Europe' -> the screen changed
- tap '🇪🇺' -> the screen changed
- tap 'Deutsche Bahn' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 33 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 3.3 ms, worst 179.8 ms over 7 taps
- frame rate after taps: 59.0 fps (11 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.grobox.liberario density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.mapbox.mapboxsdk.utils.FontUtils.getDeviceFonts(Unknown Source)
	at com.mapbox.mapboxsdk.utils.FontUtils.extractValidFont(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.localIdeographFontFamily(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.createFromAttributes(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.createFromAttributes(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at de.grobox.transportr.map.BaseMapFragment.onCreateView(Unknown Source)
	at de.grobox.transportr.map.GpsMapFragment.onCreateView(Unknown Source)
	at de.grobox.transportr.map.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.ensureInflatedFragmentView(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.addFragment(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.onCreateView(Unknown Source)
	at androidx.fragment.app.FragmentController.onCreateView(Unknown Source)
	at androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onCreateView(Unknown Source)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:234)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:82)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at de.grobox.transportr.map.MapActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

I/Mbgl-FontUtils: Couldn't map font family for local ideograph, using sans-serif instead
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
W/BottomSheetBehavior: BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: SurfaceView 0x0 not attached, 1 callbacks: surface not yet
E/FastAdapter: The bindView method of this item should set the `Tag` on its itemView (https://github.com/mikepenz/FastAdapter/blob/develop/library-core/src/main/java/com/mikepenz/fastadapter/items/AbstractItem.java#L189)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at com.mapbox.mapboxsdk.utils.FontUtils.getDeviceFonts(Unknown Source)
	at com.mapbox.mapboxsdk.utils.FontUtils.extractValidFont(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.localIdeographFontFamily(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.createFromAttributes(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapboxMapOptions.createFromAttributes(Unknown Source)
	at com.mapbox.mapboxsdk.maps.MapView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at de.grobox.transportr.map.BaseMapFragment.onCreateView(Unknown Source)
	at de.grobox.transportr.map.GpsMapFragment.onCreateView(Unknown Source)
	at de.grobox.transportr.map.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.ensureInflatedFragmentView(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.moveToState(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.addFragment(Unknown Source)
	at androidx.fragment.app.FragmentManagerImpl.onCreateView(Unknown Source)
	at androidx.fragment.app.FragmentController.onCreateView(Unknown Source)
	at androidx.fragment.app.FragmentActivity.dispatchFragmentsOnCreateView(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onCreateView(Unknown Source)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:234)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:82)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at de.grobox.transportr.map.MapActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:235)
	at lab.droid.headless.Main.main(Main.java:98)

I/Mbgl-FontUtils: Couldn't map font family for local ideograph, using sans-serif instead
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
W/BottomSheetBehavior: BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
```
