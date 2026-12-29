# Android-lite: ExodusPrivacy

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.2M
dex2jar: 1 dex files -> 6084 classes
ctorfix: 1215 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 499 shared return tails copied onto their paths in 402 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 155 with too small a max stack, 159 new arrays given a slot of their own
ctorfix: 1217 constructors put back in 1173 classes
app classes: 6278 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 20 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 32 files from the APK added to app.jar
coverage: 99.8% (38269 of 38353 framework uses), 13 missing classes, 49 missing members
type limit: already in MobiVM's compiler
sootcheck: 6922 classes, 31607 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (10)
- android.view.RoundedCorner (4)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.dispatchConfigurationChanged(Landroid/content/res/Configuration;)V (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 31607 app methods have code the JVM cannot map
lx: translated and assembled on Linux (412K for both iPhone and Simulator)
autostub: 16 classes generated (33 overrides inherited from the runtime), 50 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.lang.reflect.RecordComponent)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 1 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Apps' -> opened a dialog
- tap 'Search' -> opened a dialog
- tap 'Sort by' -> opened a dialog
- tap 'Application Logo' -> opened a dialog
- tap 'Refresh' -> opened a dialog
- tap 'Trackers' -> opened a dialog; error: droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread
- tap 'Open most frequent trackers page' -> opened a dialog
- tap 'About' -> opened a dialog
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.1 ms, 139 views measured
- one-view relayout: 0.18 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 2.7 ms, worst 479.2 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- open https://reports.exodus-privacy.eu.org/trackers/stats/

## Log (last 200 lines)
```
D/ExodusDatabaseRepository: Adding Tracker Tenjin to DB.
D/ExodusDatabaseRepository: Adding Tracker Tapstream to DB.
D/ExodusDatabaseRepository: Adding Tracker Singular to DB.
D/ExodusDatabaseRepository: Adding Tracker CallDorado to DB.
D/ExodusDatabaseRepository: Adding Tracker UXCam to DB.
D/ExodusDatabaseRepository: Adding Tracker Upsight to DB.
D/ExodusDatabaseRepository: Adding Tracker Appcelerator Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Adbrix to DB.
D/ExodusDatabaseRepository: Adding Tracker Cauly to DB.
D/ExodusDatabaseRepository: Adding Tracker Tapdaq to DB.
D/ExodusDatabaseRepository: Adding Tracker Verve to DB.
D/ExodusDatabaseRepository: Adding Tracker Apsalar to DB.
D/ExodusDatabaseRepository: Adding Tracker PingStart to DB.
D/ExodusDatabaseRepository: Adding Tracker Keen to DB.
D/ExodusDatabaseRepository: Adding Tracker Revmob to DB.
D/ExodusDatabaseRepository: Adding Tracker Emarsys Predict to DB.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread (3)
