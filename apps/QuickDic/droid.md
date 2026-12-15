# Android-lite: QuickDic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 1703 classes
ctorfix: 381 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 383 constructors put back in 340 classes
app classes: 1777 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 3272 files from the APK added to app.jar
coverage: 99.6% (21818 of 21914 framework uses), 15 missing classes, 46 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.drm.DrmManagerClient (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.ContentResolver.delete(Landroid/net/Uri;Landroid/os/Bundle;)I (3)
- android.content.Context.checkCallingOrSelfUriPermission(Landroid/net/Uri;I)I (3)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.view.View.setNextFocusLeftId(I)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
verify: 0 of 12786 app methods have code the JVM cannot map
autostub: 21 classes generated (25 overrides inherited from the runtime), 44 members added, 0 filled in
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
- framework drawable @android:drawable/menuitem_background

## Exploring (taps on the app's screens)
- tap 'Dictionaries on device' -> nothing changed
- tap 'Show' -> the screen changed
- tap 'Hide' -> the screen changed
- tap 'English' -> nothing changed
- tap '245.2MB' -> the screen changed
- tap 'EN: 1,405,968 words; 247.0MB' -> nothing changed
- tap 'French' -> nothing changed
- tap '261.2MB' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 20 views measured
- one-view relayout: 0.07 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.reimardoeffinger.quickdic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/QuickDic: Application: onCreate
D/QuickDic: onCreate:com.hughes.android.dictionary.DictionaryManagerActivity@198b6731
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: framework drawable @android:drawable/menuitem_background
D/QuickDic: prefs changed: showLocal
D/ProfileInstaller: Installing profile for de.reimardoeffinger.quickdic
D/QuickDic: prefs changed: showLocal
D/QuickDic: prefs changed: showLocal
D/QuickDic: Downloading to: EN.quickdic.v007.zip
W/QuickDic: Download started: EN.quickdic.v007.zip
W/QuickDic: checkStuckDownload: id=1, status=2, reason=0
D/QuickDic: Downloading to: FR.quickdic.v007.zip
W/QuickDic: Download started: FR.quickdic.v007.zip
```

## Not covered yet: Android parts the app called while running (calls)
- framework drawable @android:drawable/menuitem_background (2)
