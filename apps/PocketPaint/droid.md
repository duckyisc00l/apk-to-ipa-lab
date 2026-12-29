# Android-lite: PocketPaint

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1587 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 301 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 251 shared return tails copied onto their paths in 169 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 145 new arrays given a slot of their own
ctorfix: 301 constructors put back in 270 classes
app classes: 1651 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; threads given Android's stack size: 1
compat: 6 missing methods rewritten, 1 without helper, 3 classes absent from the rt
java resources: 47 files from the APK added to app.jar
coverage: 99.9% (33235 of 33283 framework uses), 6 missing classes, 30 missing members
type limit: already in MobiVM's compiler
sootcheck: 2295 classes, 15556 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.media.ExifInterface (2)
- android.view.textclassifier.TextClassifier (2)
- android.app.AppComponentFactory (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.content.pm.ComponentInfo.getIconResource()I (1)
- android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z (1)
- android.graphics.drawable.Icon.getResPackage()Ljava/lang/String; (1)
- android.media.ThumbnailUtils.createVideoThumbnail(Ljava/lang/String;I)Landroid/graphics/Bitmap; (1)
- android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem; (1)
- android.view.MenuItem.setNumericShortcut(CI)Landroid/view/MenuItem; (1)
verify: 0 of 15556 app methods have code the JVM cannot map
autostub: 8 classes generated (11 overrides inherited from the runtime), 27 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 20 (java.util.Optional, java.util.OptionalInt, java.util.OptionalLong, java.util.OptionalDouble, java.time.Duration, java.time.Instant ...)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapShader

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- tap 'Welcome To Pocket Paint' -> nothing changed
- tap 'Pocket Paint' -> nothing changed
- tap 'Undo' -> nothing changed
- tap 'Redo' -> nothing changed
- tap 'Tools' -> nothing changed
- tap 'Current' -> the screen changed
- tap 'Color' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 57 views measured
- one-view relayout: 0.04 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 0.3 ms, worst 5.6 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.catrobat.paintroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: BitmapShader
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
E/MainActivity: Application is not in test mode.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: SurfaceView 1170x2289 not attached, 0 callbacks: surface not yet
droid: SurfaceView 1170x2289 not attached, 0 callbacks: surface not yet
```

## Not covered yet: Android parts the app called while running (calls)
- BitmapShader (2)
