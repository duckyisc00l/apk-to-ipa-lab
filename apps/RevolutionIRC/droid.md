# Android-lite: RevolutionIRC

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4504 classes
ctorfix: 1000 shared return tails copied onto their paths in 594 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 98 new arrays given a slot of their own
ctorfix: 2 constructors put back in 2 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4415 (dropped 89 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 7
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 56 files from the APK added to app.jar
coverage: 99.8% (47253 of 47352 framework uses), 2 missing classes, 86 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4852 classes, 27912 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.EditText.onSelectionChanged(II)V (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.drawable.Drawable.createFromXmlInner(Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;)Landroid/graphics/drawable/Drawable; (2)
- android.graphics.drawable.Drawable.onLayoutDirectionChanged(I)Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.widget.TextView.clearComposingText()V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.ContentResolver.openFile(Landroid/net/Uri;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/os/ParcelFileDescriptor; (1)
- android.content.Context.checkCallingOrSelfUriPermission(Landroid/net/Uri;I)I (1)
- android.content.pm.ComponentInfo.getIconResource()I (1)
- android.content.res.Resources.getMovie(I)Landroid/graphics/Movie; (1)
- android.content.res.Resources.getValue(Ljava/lang/String;Landroid/util/TypedValue;Z)V (1)
verify: 0 of 27912 app methods have code the JVM cannot map
autostub: 14 classes generated (12 overrides inherited from the runtime), 83 members added, 0 filled in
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
- `explore 8` -> 3 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Revolution IRC' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Search' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 44 views measured
- one-view relayout: 0.10 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 12.5 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.mrarm.irc density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/DCCManager: Download directory: /tmp/wide/RevolutionIRC/out/headless/data/external/Download
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
