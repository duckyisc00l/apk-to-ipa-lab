# Android-lite: MPV

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1293 classes
ctorfix: 216 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 183 shared return tails copied onto their paths in 122 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 59 new arrays given a slot of their own
ctorfix: 218 constructors put back in 196 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 1338 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 17
compat: 6 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 65 files from the APK added to app.jar
coverage: 99.8% (25292 of 25344 framework uses), 5 missing classes, 37 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1775 classes, 9684 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.RemoteAction (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.PictureInPictureParams$Builder.setActions(Ljava/util/List;)Landroid/app/PictureInPictureParams$Builder; (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
- android.graphics.Bitmap.createBitmap(Landroid/graphics/Picture;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Drawable.isProjected()Z (1)
- android.graphics.drawable.DrawableWrapper.hasFocusStateSpecified()Z (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
verify: 0 of 9684 app methods have code the JVM cannot map
lx: translated and assembled on Linux (79M for both iPhone and Simulator)
autostub: 10 classes generated (15 overrides inherited from the runtime), 35 members added, 0 filled in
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
- `explore 8` -> 3 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'OPEN DOCUMENT TREE' -> opened a menu or pop-up
- tap 'OPEN URL' -> opened a dialog
- tap 'FILE PICKER (LEGACY)' -> opened FilePickerActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 20 views measured
- one-view relayout: 0.08 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 15.7 ms, worst 36.8 ms over 3 taps
- frame rate after taps: 59.8 fps (1 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start is.xyz.mpv density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for is.xyz.mpv
droid-toast: Picking a whole folder isn't possible on iPhone
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/mpv: FilePickerActivity: created
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/mpv: FilePickerActivity: showing file picker
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
