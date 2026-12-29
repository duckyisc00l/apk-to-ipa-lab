# Android-lite: NextcloudCookbook

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 3473 classes
ctorfix: 584 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1535 shared return tails copied onto their paths in 731 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 202 with too small a max stack, 108 new arrays given a slot of their own
ctorfix: 585 constructors put back in 545 classes
app classes: 3578 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 18 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 95 files from the APK added to app.jar
coverage: 99.8% (37761 of 37853 framework uses), 10 missing classes, 64 missing members
type limit: already in MobiVM's compiler
sootcheck: 4222 classes, 22152 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.os.NetworkOnMainThreadException (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.Context.checkCallingOrSelfUriPermission(Landroid/net/Uri;I)I (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier; (2)
- android.widget.TextView.setImeHintLocales(Landroid/os/LocaleList;)V (2)
verify: 0 of 22152 app methods have code the JVM cannot map
autostub: 13 classes generated (55 overrides inherited from the runtime), 64 members added, 0 filled in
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

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 18 views measured
- one-view relayout: 0.58 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.micmun.android.nextcloudcookbook density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MainApplication: Starting app
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.micmun.android.nextcloudcookbook
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
