# Android-lite: WiFiAnalyzer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 1587 classes
ctorfix: 283 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 81 with too small a max stack
ctorfix: 285 constructors put back in 256 classes
app classes: 1642 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 11 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 72 files from the APK added to app.jar
coverage: 99.6% (26377 of 26477 framework uses), 17 missing classes, 52 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.view.ContentInfo (3)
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
verify: 0 of 11646 app methods have code the JVM cannot map
autostub: 23 classes generated (42 overrides inherited from the runtime), 50 members added, 0 filled in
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
- full relayout: 0.7 ms, 115 views measured
- one-view relayout: 0.06 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vrem.wifianalyzer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ProfileInstaller: Installing profile for com.vrem.wifianalyzer
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
