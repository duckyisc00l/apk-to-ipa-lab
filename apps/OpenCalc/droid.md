# Android-lite: OpenCalc

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1495 classes
ctorfix: 258 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 797 shared return tails copied onto their paths in 369 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 63 new arrays given a slot of their own
ctorfix: 258 constructors put back in 230 classes
app classes: 1553 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 7 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 67 files from the APK added to app.jar
coverage: 99.7% (30605 of 30682 framework uses), 9 missing classes, 54 missing members
type limit: already in MobiVM's compiler
sootcheck: 2197 classes, 13913 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.widget.TextView.isCursorVisible()Z (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
verify: 0 of 13913 app methods have code the JVM cannot map
autostub: 19 classes generated (30 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.TextView.isCursorVisible()

## Exploring (taps on the app's screens)
- tap 'exponent' -> nothing changed
- tap 'scientific mode switch' -> the screen changed
- tap 'RAD' -> the screen changed
- tap 'DEG' -> the screen changed
- tap 'sin' -> the screen changed
- tap 'cos' -> the screen changed
- tap 'tan' -> the screen changed
- tap 'INV' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 104 views measured
- one-view relayout: 0.41 ms, 91 views measured

## Speed on the bench (taps)
- tap response: median 1.9 ms, worst 3.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start com.darkempire78.opencalculator density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus n.x{2b40ff9c id 7f09011b}
D/ProfileInstaller: Installing profile for com.darkempire78.opencalculator
droid-missing: android.widget.TextView.isCursorVisible()
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.isCursorVisible() (2)
