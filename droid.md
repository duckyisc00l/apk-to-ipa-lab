# Android-lite: wTransportr

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4051 classes
ctorfix: 18 interface-method calls fixed in 6 classes
ctorfix: 1140 shared return tails copied onto their paths in 662 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 105 with too small a max stack, 80 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4051 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 522
compat: 17 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 49 files from the APK added to app.jar
coverage: 99.8% (40547 of 40629 framework uses), 7 missing classes, 57 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.database.AbstractWindowedCursor (2)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.getDrawingCache()Landroid/graphics/Bitmap; (2)
- android.view.View.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.View.onTrackballEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onSaveInstanceState(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V (1)
- android.app.ActivityManager.getLauncherLargeIconSize()I (1)
verify: 0 of 27697 app methods have code the JVM cannot map
autostub: 9 classes generated (16 overrides inherited from the runtime), 59 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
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
- full relayout: 1.1 ms, 33 views measured
- one-view relayout: 0.17 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 5.0 ms, worst 163.5 ms over 7 taps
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
