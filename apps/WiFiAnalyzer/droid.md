# Android-lite: WiFiAnalyzer

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1587 classes
ctorfix: 283 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 304 shared return tails copied onto their paths in 173 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 81 with too small a max stack, 55 new arrays given a slot of their own
ctorfix: 285 constructors put back in 256 classes
app classes: 1642 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 72 files from the APK added to app.jar
coverage: 99.7% (26397 of 26477 framework uses), 13 missing classes, 49 missing members
type limit: already in MobiVM's compiler
sootcheck: 2079 classes, 11646 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.RoundedCorner (4)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.net.wifi.ScanResult$InformationElement (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.net.wifi.WifiSsid (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
verify: 0 of 11646 app methods have code the JVM cannot map
autostub: 17 classes generated (35 overrides inherited from the runtime), 47 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Access Points' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Filter' -> opened a dialog
- tap 'Pause' -> the screen changed
- tap 'Play' -> the screen changed
- tap 'No Data' -> nothing changed
- tap 'Channel Rating' -> the screen changed
- tap '2.4 GHz' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 115 views measured
- one-view relayout: 0.10 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 3.5 ms, worst 35.7 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vrem.wifianalyzer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.vrem.wifianalyzer
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
