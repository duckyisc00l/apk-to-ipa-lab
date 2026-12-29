# Android-lite: Kore

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 5222 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1717 shared return tails copied onto their paths in 1061 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 215 with too small a max stack, 172 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 5218 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 84 classes absent from the rt
java resources: 74 files from the APK added to app.jar
coverage: 99.8% (43554 of 43659 framework uses), 12 missing classes, 75 missing members
type limit: already in MobiVM's compiler
sootcheck: 5655 classes, 35536 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (6)
- android.media.VolumeProvider (3)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.res.loader.ResourcesProvider (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.media.browse.MediaBrowser$ConnectionCallback (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
verify: 0 of 35536 app methods have code the JVM cannot map
autostub: 20 classes generated (37 overrides inherited from the runtime), 77 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 47 (javax.jmdns.JmDNS, javax.jmdns.impl.DNSStatefulObject, javax.jmdns.impl.DNSTaskStarter, javax.jmdns.impl.JmDNSImpl, javax.jmdns.impl.util.NamedThreadFactory, javax.jmdns.impl.DNSCache ...)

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

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 20 views measured
- one-view relayout: 0.08 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 12.4 ms, worst 12.4 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.xbmc.kore density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.xbmc.kore
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
