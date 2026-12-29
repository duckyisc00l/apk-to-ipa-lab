# Android-lite: Shelter

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1571 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 584 shared return tails copied onto their paths in 317 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 39 with too small a max stack, 55 new arrays given a slot of their own
ctorfix: 149 constructors put back in 141 classes
app classes: 1567 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.6% (32520 of 32649 framework uses), 9 missing classes, 84 missing members
type limit: already in MobiVM's compiler
sootcheck: 2211 classes, 14397 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.text.Annotation (3)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.nfc.cardemulation.HostApduService (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.admin.DevicePolicyManager.addCrossProfileIntentFilter(Landroid/content/ComponentName;Landroid/content/IntentFilter;I)V (14)
- android.app.admin.DevicePolicyManager.setApplicationHidden(Landroid/content/ComponentName;Ljava/lang/String;Z)Z (8)
- android.app.admin.DevicePolicyManager.clearUserRestriction(Landroid/content/ComponentName;Ljava/lang/String;)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.app.admin.DevicePolicyManager.isApplicationHidden(Landroid/content/ComponentName;Ljava/lang/String;)Z (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.os.ParcelFileDescriptor.createPipe()[Landroid/os/ParcelFileDescriptor; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
verify: 0 of 14397 app methods have code the JVM cannot map
autostub: 13 classes generated (26 overrides inherited from the runtime), 82 members added, 0 filled in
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
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 30 views measured
- one-view relayout: 0.13 ms, 27 views measured

## Speed on the bench (taps)
- tap response: median 9.2 ms, worst 9.2 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.typeblog.shelter density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
droid-missing: drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)
D/ProfileInstaller: Installing profile for net.typeblog.shelter
```

## Not covered yet: Android parts the app called while running (calls)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set) (2)
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set) (2)
