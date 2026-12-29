# Android-lite: Termux

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2696 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 1009 shared return tails copied onto their paths in 544 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 85 with too small a max stack, 100 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 2695 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 5
compat: 21 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (35100 of 35186 framework uses), 6 missing classes, 55 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3132 classes, 19930 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.view.ActionMode$Callback2 (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.showContextMenu()Z (4)
- android.text.TextPaint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)Landroid/graphics/drawable/Drawable; (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; (2)
- android.view.ActionMode.hide(J)V (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.ViewParent.getChildVisibleRect(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Point;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.widget.PopupWindow.setEnterTransition(Landroid/transition/Transition;)V (2)
verify: 0 of 19930 app methods have code the JVM cannot map
lx: translated and assembled on Linux (57M for both iPhone and Simulator)
autostub: 8 classes generated (3 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'ESC' -> opened a dialog
- tap 'HOME' -> nothing changed
- tap 'END' -> nothing changed
- tap 'PGUP' -> nothing changed
- tap 'CTRL' -> nothing changed
- tap 'ALT' -> nothing changed
- tap 'PGDN' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 62 views measured
- one-view relayout: 0.03 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.4 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)
- notify Termux Crash Report: 
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start com.termux density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Termux:SharedProperties: Not loading properties since file is null
audio: player /tmp/wide/Termux/out/work/bundle/res/raw/bell.ogg
E/Termux:TermuxInstaller: (150) FileUtils Error: The termux files directory not found at path "/data/data/com.termux/files".
TERMUX_FILES_DIR: `/data/data/com.termux/files`
E/Termux:SELinuxUtils: Failed to call getFileContext() method of android.os.SELinux class:
java.lang.ClassNotFoundException: android.os.SELinux
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "/system/bin/sh": an iPhone app can't start other programs (2)
- Cannot run program "/system/bin/getprop": an iPhone app can't start other programs (1)
