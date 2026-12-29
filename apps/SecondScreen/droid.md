# Android-lite: SecondScreen

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 1929 classes
ctorfix: 369 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: org.lsposed.hiddenapibypass.c is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.d is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.a is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.g is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.f is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.h is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.e is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.b is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: org.lsposed.hiddenapibypass.i is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 895 shared return tails copied onto their paths in 430 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 369 constructors put back in 331 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 2009 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.7% (33017 of 33106 framework uses), 9 missing classes, 63 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2653 classes, 17638 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.content.Intent$ShortcutIconResource (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.bluetooth.BluetoothAdapter.enable()Z (4)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.app.ActivityManager$RunningServiceInfo.service:Landroid/content/ComponentName; (2)
- android.bluetooth.BluetoothAdapter.disable()Z (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 17638 app methods have code the JVM cannot map
autostub: 19 classes generated (30 overrides inherited from the runtime), 61 members added, 0 filled in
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

## Missing Android features hit
- android.view.Window.setDecorCaptionShade()

## Exploring (taps on the app's screens)
- tap 'SecondScreen' -> opened a dialog
- tap 'Welcome to SecondScreen' -> opened a dialog
- tap 'DECLINE' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 35 views measured
- one-view relayout: 0.04 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.3 ms, worst 9.2 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.secondscreen.free density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.Window.setDecorCaptionShade()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.farmerbb.secondscreen.free
droid-toast: iPhone can't install Android apps
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setDecorCaptionShade() (2)
- Cannot run program "su": an iPhone app can't start other programs (1)
