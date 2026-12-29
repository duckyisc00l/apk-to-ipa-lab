# Android-lite: wKOReader

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 20M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 719 classes
ctorfix: 316 shared return tails copied onto their paths in 159 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 39 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 718 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 3
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 3 files from the APK added to app.jar
coverage: 99.6% (13011 of 13059 framework uses), 4 missing classes, 35 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)Landroid/graphics/drawable/Drawable; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)
- android.app.Activity.setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Activity.setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.content.pm.ComponentInfo.getIconResource()I (1)
- android.content.res.Resources.getMovie(I)Landroid/graphics/Movie; (1)
- android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.getValueForDensity(IILandroid/util/TypedValue;Z)V (1)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (1)
- android.content.res.Resources.parseBundleExtras(Landroid/content/res/XmlResourceParser;Landroid/os/Bundle;)V (1)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (1)
- android.text.TextPaint.isElegantTextHeight()Z (1)
- android.view.MenuItem.setAlphabeticShortcut(CI)Landroid/view/MenuItem; (1)
verify: 0 of 6851 app methods have code the JVM cannot map
autostub: 6 classes generated (3 overrides inherited from the runtime), 33 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 4 in  2289x1170, 64 or more colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.01 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.koreader.launcher.fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MainActivity: loading libluajit-launcher
I/MainActivity: loading libluajit
I/Assets: loading koreader-monolibtic
I/DeviceInfo: MANUFACTURER: apple
BRAND       : apple
MODEL       : iphone
DEVICE      : iphone
PRODUCT     : iphone
HARDWARE    : apple
I/Lights: Using Generic driver
V/Surface: Using Native Content implementation
V/MainActivity: native orientation: landscape
V/EventReceiver: Filtering 3 events: 
android.intent.action.ACTION_POWER_CONNECTED
android.intent.action.ACTION_POWER_DISCONNECTED
android.intent.action.DOWNLOAD_COMPLETE

V/Timeout: onResume: updating system timeout: 0
V/Timeout: onResume
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/Surface: surface changed {
  width:  2289
  height: 1170
  format: RGBA_8888
}
I/Assets: New install
V/Assets: Uncompressing module/koreader.7z
I/Assets: update installed in 808 milliseconds

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
