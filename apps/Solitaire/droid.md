# Android-lite: Solitaire

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1279 classes
ctorfix: 1129 shared return tails copied onto their paths in 492 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 18 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 1279 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.9% (46907 of 46939 framework uses), 4 missing classes, 22 missing members
type limit: already in MobiVM's compiler
sootcheck: 1716 classes, 11782 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.support.v7.widget.SearchView$SearchAutoComplete (1)
- android.support.v7.widget.am (1)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.ResolveInfo.specificIndex:I (4)
- android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode; (3)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.pm.ActivityInfo.getIconResource()I (1)
- android.content.res.Resources.getMovie(I)Landroid/graphics/Movie; (1)
- android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
- android.content.res.Resources.parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V (1)
- android.view.View.addTouchables(Ljava/util/ArrayList;)V (1)
- android.view.View.isHorizontalScrollBarEnabled()Z (1)
- android.view.View.isVerticalScrollBarEnabled()Z (1)
- android.view.View.requestFitSystemWindows()V (1)
- android.view.Window$Callback.onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V (1)
- android.view.animation.AnticipateInterpolator.<init>(Landroid/content/Context;Landroid/util/AttributeSet;)V (1)
verify: 0 of 11782 app methods have code the JVM cannot map
autostub: 3 classes generated (3 overrides inherited from the runtime), 24 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawing onto a bitmap decoded from an image

## Exploring (taps on the app's screens)
- tap 'Open navigation drawer' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 63 views measured
- one-view relayout: 0.14 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 0.4 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tobiasbielefeld.solitaire density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawing onto a bitmap decoded from an image
```

## Not covered yet: Android parts the app called while running (calls)
- drawing onto a bitmap decoded from an image (2)
