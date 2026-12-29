# Android-lite: Equate

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 914 classes
ctorfix: 296 shared return tails copied onto their paths in 173 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 39 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 914 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 3 files from the APK added to app.jar
coverage: 99.9% (37294 of 37327 framework uses), 2 missing classes, 25 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1351 classes, 7604 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V (3)
- android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode; (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.pm.ActivityInfo.getIconResource()I (1)
- android.content.res.Resources.getMovie(I)Landroid/graphics/Movie; (1)
- android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
- android.content.res.Resources.parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V (1)
- android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem; (1)
- android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem; (1)
- android.view.View.addTouchables(Ljava/util/ArrayList;)V (1)
- android.view.View.requestFitSystemWindows()V (1)
- android.view.Window$Callback.onPointerCaptureChanged(Z)V (1)
- android.view.animation.AnticipateInterpolator.<init>(Landroid/content/Context;Landroid/util/AttributeSet;)V (1)
- android.view.animation.AnticipateOvershootInterpolator.<init>(Landroid/content/Context;Landroid/util/AttributeSet;)V (1)
verify: 0 of 7604 app methods have code the JVM cannot map
autostub: 3 classes generated (3 overrides inherited from the runtime), 25 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Currency' -> opened a dialog
- tap 'Temp' -> nothing changed
- tap 'Weight' -> opened a menu or pop-up
- tap 'Length' -> the screen changed
- tap 'Area' -> the screen changed
- tap 'Volume' -> the screen changed
- tap 'Speed' -> the screen changed
- tap 'Time' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 147 views measured
- one-view relayout: 0.04 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 3.4 ms, worst 10.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.llamacorp.equate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-toast: Updated atTue Dec 29 17:40:41 UTC 2026
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
